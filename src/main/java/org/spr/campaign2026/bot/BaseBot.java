package org.spr.campaign2026.bot;

import jakarta.ws.rs.core.Link;
import org.spr.campaign2026.bot.service.LinkService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class BaseBot extends TelegramLongPollingBot {

    private final String botUsername;
    private final String botToken;
    private final LinkService linkService;

    public BaseBot(@Value("${telegram.bot.username}") String botUsername,
                   @Value("${telegram.bot.token}") String botToken,
                   LinkService linkService) {
        super(botToken);
        this.botUsername = botUsername;
        this.botToken = botToken;
        this.linkService = linkService;
    }

    @Override
    public void onUpdateReceived(Update update) {
        System.out.println("Update received: " + update);

        if (update.hasMessage() && update.getMessage().hasText()) {
            Long chatId = update.getMessage().getChatId();
            String userInput = update.getMessage().getText().toString().trim();
            String link;
            String responseText;
            String helpResponseText =
                    "\uD83D\uDCCD Welcome! Here’s how to use the map:\n" +
                            "1️⃣ Type /start to begin.\n" +
                            "2️⃣ Open the map that shows up.\n" +
                            "3️⃣ Get back to this bot and enter the territory number to get its location.\n\n" +
                            "እንኳን በደህና መጡ! ካርታውን እንዴት እንደሚጠቀሙበት እነሆ፦\n" +
                            "1️⃣ ለመጀመር /start ብለው ይጻፉ\n" +
                            "2️⃣ ቀጥሎ የመጣውን ካርታ ይክፈቱ (ይጫኑ)\n" +
                            "3️⃣ ተመልሰው ወደ ቴሌግራሙ በመመልስ የተሰጦትን ክልል ቁጥር በመጻፍ ቦታውን ያግኙ";
            if (userInput.equalsIgnoreCase("/start") || userInput.equalsIgnoreCase("start")) {
                // Special handling for /start
                responseText = "https://www.google.com/maps/d/u/0/edit?mid=1k6TvrfYDaP9gETSCgofPDEWEQz4dsy4&usp=sharing"; // link you want to send for /start
            } else if (userInput.equalsIgnoreCase("/help")) {
                responseText= helpResponseText;
            } else {
                // Lookup link from JSON
                link = linkService.resolveLink(userInput);
                responseText = (link != null) ? link : "Invalid input. Type /help for instructions on how to proceed. \n" +
                        "የተሳሳተ ነገር ተጭነዋል፡ መቀጠል እንዴት እንደሚቻል ለማየት እባክዎትን /help ይጫኑ:: ";
            }
            SendMessage message = SendMessage.builder()
                    .chatId(chatId.toString())
                    .text(responseText)
                    .build();

            try {
                execute(message);
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public String getBotToken() {
        return botToken;
    }
}
