package com.orderbook.trade.model;

import java.math.BigDecimal;

import lombok.Data;

/**
 * 
 */
@Data
public class OrderRequest {

    /**
	 * 
	 */
	private OrderSide orderSide;
    private BigDecimal price;
    private String symbol;
    private BigDecimal quantity;
        
}
