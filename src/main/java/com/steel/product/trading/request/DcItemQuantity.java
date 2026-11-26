package com.steel.product.trading.request;

import java.math.BigDecimal;

import lombok.Data;

/** Quantity actually dispatched for one enquiry item on a delivery challan. */
@Data
public class DcItemQuantity {
	private Integer enquiryChildId;
	private BigDecimal qty1;
	private BigDecimal qty2;
}
