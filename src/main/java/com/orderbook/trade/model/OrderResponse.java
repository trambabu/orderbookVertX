package com.orderbook.trade.model;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 
 */
@Data
@AllArgsConstructor
public class OrderResponse {
	
	private String orderId;
    private String status;
    private java.math.BigDecimal filledQuantity;
    private java.math.BigDecimal remainingQuantity;


}
