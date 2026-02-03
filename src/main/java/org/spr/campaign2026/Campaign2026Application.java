package org.spr.campaign2026;

import org.spr.campaign2026.bot.BaseBot;
import org.spr.campaign2026.bot.service.LinkService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@SpringBootApplication(scanBasePackages = "org.spr.campaign2026")
public class Campaign2026Application {

    public static void main(String[] args) throws TelegramApiException {
        ConfigurableApplicationContext context = SpringApplication.run(Campaign2026Application.class, args);
        BaseBot bot = context.getBean(BaseBot.class);

        TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
        botsApi.registerBot(bot);

        System.out.println("LinkService bean: " + context.getBean(LinkService.class));
        System.out.println("Bot registered and polling started");
    }

}
