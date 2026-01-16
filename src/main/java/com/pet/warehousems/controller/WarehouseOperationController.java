package com.pet.warehousems.controller;

import com.pet.warehousems.dto.OperationRequest;
import com.pet.warehousems.service.WarehouseOperationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/warehouse")
public class WarehouseOperationController {

    private final WarehouseOperationService operationService;

    public WarehouseOperationController(WarehouseOperationService operationService) {
        this.operationService = operationService;
    }

    @PostMapping("/{productId}/income")
    @ResponseStatus(HttpStatus.OK)
    public void income(
            @PathVariable Long productId,
            @RequestBody OperationRequest request
            ) {
        operationService.income(productId, request.getAmount());
    }

    @PostMapping("/{productId}/outcome")
    @ResponseStatus(HttpStatus.OK)
    public void outcome(
            @PathVariable Long productId,
            @RequestBody OperationRequest request
    ) {
        operationService.outcome(productId, request.getAmount());
    }
}
