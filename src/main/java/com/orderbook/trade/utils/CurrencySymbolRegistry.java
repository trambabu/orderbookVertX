package com.orderbook.trade.utils;

import java.util.Set;

/**
 * 
 */
public class CurrencySymbolRegistry {
	
	private static final Set<String> VALID_SYMBOLS = Set.of(
	        "BTCZAR",
	        "ETHZAR",
	        "USDZAR"
	    );

	    public static boolean isValid(String symbol) {
	    	 return symbol != null && VALID_SYMBOLS.contains(symbol);
	    }

	    public static Set<String> getAllSymbols() {
	        return VALID_SYMBOLS;
	    }
}
