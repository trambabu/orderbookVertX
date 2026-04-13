package com.orderbook.trade.model;

import java.math.BigDecimal;
import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * Order Model Class
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private String id;
    private BigDecimal price;
    private String symbol;
    private BigDecimal quantity;
    private BigDecimal remainingQuantity;
    private BigDecimal filledQuantity;
    private OrderSide orderSide;
    private Instant timestamp;
    private boolean active = true;
}

