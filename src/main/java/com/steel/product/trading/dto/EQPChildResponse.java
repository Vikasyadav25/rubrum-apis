package com.steel.product.trading.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class EQPChildResponse {

	private Integer enquiryChildId;

	private Integer itemId;
	
	private String itemName;

	private String itemSpecs;

	private String make;

	private String altMake;
	
	private Integer locationId;
	
	private String locationName;

	private BigDecimal qty1;

	private String unit1;

	private BigDecimal qty2;

	/** Quantities entered on the delivery challan; null means the quoted qty1 / qty2 were dispatched. */
	private BigDecimal dcQty1;

	private BigDecimal dcQty2;

	private String unit2;

	private BigDecimal rate;

	private String chargeableUnit;

	private BigDecimal amount;

	private String estimateDeliveryDate;

	private String remarks;
	
	private String status;

	/** Weighted average landed cost per KG from inward costing (item value + share of additional charges, excl. GST). */
	private BigDecimal averageCost;

	/** Active KG_PER_PC unit weight from material master. */
	private BigDecimal unitWeightKg;

}
