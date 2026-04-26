package com.telegram.storage;

import com.telegram.model.TradingSignal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Slf4j
@Component
public class SignalStorage {
    
    private final List<TradingSignal> signals = new CopyOnWriteArrayList<>();
    private static final String LOG_FILE = "./logs/signals.log";
    private static final DateTimeFormatter formatter = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public void saveSignal(TradingSignal signal) {
        // Add to memory
        signals.add(signal);
        
        // Save to file
        saveToFile(signal);
        
        log.info("💾 Signal saved: {}", signal.getId());
    }
    
    private void saveToFile(TradingSignal signal) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true);
             PrintWriter pw = new PrintWriter(fw)) {
            
            String logEntry = String.format(
                "%s | %s | %s %s @ %.2f | ID: %s",
                signal.getTimestamp().format(formatter),
                signal.getChatId(),
                signal.getSymbol(),
                signal.getAction(),
                signal.getPrice(),
                signal.getId()
            );
            
            pw.println(logEntry);
            
        } catch (IOException e) {
            log.error("❌ File save failed: {}", e.getMessage());
        }
    }
    
    public int getSignalCount() {
        return signals.size();
    }
    
    public String getRecentSignalsFormatted() {
        return signals.stream()
            .skip(Math.max(0, signals.size() - 5))
            .map(s -> String.format(
                "%s %s @ ₹%.2f (%s)",
                s.getSymbol(),
                s.getAction(),
                s.getPrice(),
                s.getTimestamp().format(DateTimeFormatter.ofPattern("HH:mm"))
            ))
            .collect(Collectors.joining("\n"));
    }
}
