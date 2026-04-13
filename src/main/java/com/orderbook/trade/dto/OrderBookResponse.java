package com.orderbook.trade.dto;

import java.util.List;

import lombok.Data;

@Data
public class OrderBookResponse {
	private List<OrderBookLevel> asks;
    private List<OrderBookLevel> bids;
}
