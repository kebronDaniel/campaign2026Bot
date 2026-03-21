package org.spr.campaign2026.bot.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Map;

@Service
public class LinkService {

    private Map<String, String> linkmap;

    @Value("${links.file}")
    private String links;

    @PostConstruct
    public void init() throws Exception{

        ObjectMapper objectMapper = new ObjectMapper();
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(links);

        if (inputStream == null) throw new RuntimeException("Resource not found");
        linkmap = objectMapper.readValue(inputStream, new TypeReference<Map<String, String>>() {});
    }

    public String resolveLink(String input){
        return linkmap.get(input);
    }
}
