/**
 * 
 */
package com.orderbook.trade.dto;

import java.math.BigDecimal;
import java.time.Instant;

import com.orderbook.trade.model.OrderSide;

import lombok.Data;

/**
 *  Trade model class
 */
@Data
public class Trade {
	 private String id;
	    private BigDecimal price;
	    private BigDecimal quantity;
	    private Instant tradedAt;
	    private OrderSide takerSide;
	    private long sequenceId;
	    private BigDecimal quoteVolume;
	    private String symbol;
}
