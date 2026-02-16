package com.crio.OrderManagement.dto;

import java.util.List;

import lombok.Data;

@Data
public class OrderRequestDTO {
    private Long customerId;
    private List<Long> itemIds;
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public List<Long> getItemIds() {
		return itemIds;
	}
	public void setItemIds(List<Long> itemIds) {
		this.itemIds = itemIds;
	}
}

