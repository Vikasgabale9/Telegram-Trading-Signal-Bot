package com.telegram.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class TelegramBot extends TelegramLongPollingBot {
    
    @Value("${telegram.bot.username}")
    private String botUsername;
    
    @Value("${telegram.bot.token}")
    private String botToken;
    
    // ✅ यह line बदलो - @Lazy add करो
    @Autowired
    @Lazy
    private SignalProcessor signalProcessor;
    
    @Override
    public String getBotUsername() {
        return botUsername;
    }
    
    @Override
    public String getBotToken() {
        return botToken;
    }
    
    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return;
        }
        
        String messageText = update.getMessage().getText();
        Long chatId = update.getMessage().getChatId();
        String userName = update.getMessage().getFrom().getFirstName();
        
        log.info("📩 Message from {}: {}", userName, messageText);
        
        if (messageText.startsWith("/")) {
            handleCommand(chatId, messageText);
            return;
        }
        
        signalProcessor.processMessage(chatId, messageText);
    }
    
    private void handleCommand(Long chatId, String command) {
        if (command.equals("/start")) {
            sendReply(chatId, 
                "🤖 Telegram Signal Backend Active!\n\n" +
                "Send signals in format:\n" +
                "SYMBOL BUY/SELL @ PRICE\n\n" +
                "Examples:\n" +
                "RELIANCE BUY @ 2450\n" +
                "TCS SELL @ 3500\n\n" +
                "Commands:\n" +
                "/help - Help\n" +
                "/status - Status\n" +
                "/list - Recent signals");
        } 
        else if (command.equals("/help")) {
            sendReply(chatId, 
                "📖 Signal Format:\n\n" +
                "SYMBOL BUY/SELL @ PRICE\n\n" +
                "Symbol: RELIANCE, TCS, INFY, HDFCBANK\n" +
                "Action: BUY or SELL\n" +
                "Price: Entry price\n\n" +
                "Example: HDFCBANK BUY @ 1650");
        } 
        else if (command.equals("/status")) {
            int count = signalProcessor.getSignalCount();
            sendReply(chatId, 
                "✅ Backend: Running\n" +
                "📊 Total Signals: " + count);
        } 
        else if (command.equals("/list")) {
            String signals = signalProcessor.getRecentSignals();
            if (signals.isEmpty()) {
                sendReply(chatId, "📋 No signals yet!");
            } else {
                sendReply(chatId, "📋 Recent Signals:\n\n" + signals);
            }
        } 
        else {
            sendReply(chatId, "❓ Unknown command. Type /help");
        }
    }
    
    public void sendReply(Long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId.toString());
        message.setText(text);
        
        try {
            execute(message);
        } catch (TelegramApiException e) {
            log.error("❌ Send failed: {}", e.getMessage());
        }
    }
}
