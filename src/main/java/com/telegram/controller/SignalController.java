package com.telegram.controller;
import com.telegram.storage.SignalStorage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/signals")
@CrossOrigin(origins = "*")
public class SignalController {
    
    @Autowired
    private SignalStorage signalStorage;
    
    /**
     * सभी signals दिखाओ
     * URL: http://localhost:8080/api/signals/all
     */
    @GetMapping("/all")
    public ResponseEntity<?> getAllSignals() {
        try {
            int count = signalStorage.getSignalCount();
            String formatted = signalStorage.getRecentSignalsFormatted();
            
            return ResponseEntity.ok(Map.of(
                "status", "success",
                "totalSignals", count,
                "signals", formatted
            ));
        } catch (Exception e) {
            log.error("Error fetching signals: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of(
                "status", "error",
                "message", e.getMessage()
            ));
        }
    }
    
    /**
     * कुल signals की count
     * URL: http://localhost:8080/api/signals/count
     */
    @GetMapping("/count")
    public ResponseEntity<?> getSignalCount() {
        int count = signalStorage.getSignalCount();
        return ResponseEntity.ok(Map.of(
            "totalSignals", count,
            "message", "Total signals stored"
        ));
    }
    
    /**
     * Health check 
     * URL: http://localhost:8080/api/signals/health
     */
    @GetMapping("/health")
    public ResponseEntity<?> health() {
        return ResponseEntity.ok(Map.of(
            "status", "healthy",
            "message", "Backend is running",
            "timestamp", System.currentTimeMillis()
        ));
    }
}
