package com.telegram.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TradingSignal {
    private String id;
    private String symbol;          // RELIANCE, TCS
    private String action;          // BUY, SELL
    private Double price;
    private LocalDateTime timestamp;
    private String originalMessage;
    private Long chatId;
}
