package com.telegram.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;
import com.telegram.service.TelegramBot;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
public class BotConfig {
    
    @Bean
    public TelegramBotsApi telegramBotsApi(TelegramBot bot) {
        try {
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botsApi.registerBot(bot);
            log.info("✅ Telegram Bot Started Successfully!");
            return botsApi;
        } catch (TelegramApiException e) {
            log.error("❌ Bot Registration Failed: {}", e.getMessage());
            throw new RuntimeException("Failed to register bot", e);
        }
    }
}
