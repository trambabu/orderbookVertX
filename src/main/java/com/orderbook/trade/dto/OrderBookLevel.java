package com.orderbook.trade.dto;

import lombok.Data;

@Data
public class OrderBookLevel {
	private String side;
    private String price;
    private String quantity;
    private String currencyPair;
    private int orderCount;
}
