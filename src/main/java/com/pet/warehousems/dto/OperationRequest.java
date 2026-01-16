package com.pet.warehousems.dto;

import lombok.Data;

@Data
public class OperationRequest {
    private Integer amount;

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }
}
