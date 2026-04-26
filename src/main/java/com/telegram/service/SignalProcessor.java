package com.telegram.service;

import com.telegram.model.TradingSignal;
import com.telegram.storage.SignalStorage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Service
public class SignalProcessor {
    
    @Autowired
    private SignalStorage storage;
    
    // ✅ यह line बदलो - @Lazy add करो
    @Autowired
    @Lazy
    private TelegramBot bot;
    
    private static final Pattern SIGNAL_PATTERN = Pattern.compile(
        "([A-Z]+)\\s+(BUY|SELL)\\s+@\\s+([0-9.]+)",
        Pattern.CASE_INSENSITIVE
    );
    
    public void processMessage(Long chatId, String message) {
        TradingSignal signal = parseSignal(chatId, message);
        
        if (signal != null) {
            storage.saveSignal(signal);
            
            log.info("📍 SIGNAL: {} {} @ ₹{}", 
                signal.getSymbol(), 
                signal.getAction(), 
                signal.getPrice());
            
            bot.sendReply(chatId, formatConfirmation(signal));
        } else {
            bot.sendReply(chatId, 
                "⚠️ Invalid format!\n\n" +
                "Use: SYMBOL BUY/SELL @ PRICE\n" +
                "Example: RELIANCE BUY @ 2450\n\n" +
                "Type /help for more info");
        }
    }
    
    private TradingSignal parseSignal(Long chatId, String message) {
        Matcher matcher = SIGNAL_PATTERN.matcher(message.toUpperCase());
        
        if (matcher.find()) {
            return TradingSignal.builder()
                .id(UUID.randomUUID().toString())
                .symbol(matcher.group(1))
                .action(matcher.group(2))
                .price(Double.parseDouble(matcher.group(3)))
                .timestamp(LocalDateTime.now())
                .originalMessage(message)
                .chatId(chatId)
                .build();
        }
        
        return null;
    }
    
    private String formatConfirmation(TradingSignal signal) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String emoji = signal.getAction().equals("BUY") ? "🟢" : "🔴";
        
        return String.format(
            "%s Signal Saved!\n\n" +
            "📊 Symbol: %s\n" +
            "🎯 Action: %s\n" +
            "💰 Price: ₹%.2f\n" +
            "⏰ Time: %s\n" +
            "🆔 ID: %s",
            emoji,
            signal.getSymbol(),
            signal.getAction(),
            signal.getPrice(),
            signal.getTimestamp().format(formatter),
            signal.getId().substring(0, 8)
        );
    }
    
    public int getSignalCount() {
        return storage.getSignalCount();
    }
    
    public String getRecentSignals() {
        return storage.getRecentSignalsFormatted();
    }
}
