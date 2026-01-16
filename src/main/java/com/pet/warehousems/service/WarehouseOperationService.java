package com.pet.warehousems.service;

import com.pet.warehousems.entity.Operation;
import com.pet.warehousems.entity.WarehouseOperation;
import com.pet.warehousems.repository.ProductRepository;
import com.pet.warehousems.repository.WarehouseOperationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WarehouseOperationService {

    private final ProductRepository productRepository;
    private final WarehouseOperationRepository operationRepository;

    public WarehouseOperationService(ProductRepository productRepository, WarehouseOperationRepository operationRepository) {
        this.productRepository = productRepository;
        this.operationRepository = operationRepository;
    }

    @Transactional
    public void income(Long productId, Integer amount) {
        var product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setQuantity(product.getQuantity() + amount);

        WarehouseOperation operation = new WarehouseOperation();
        operation.setProduct(product);
        operation.setAmount(amount);
        operation.setType(Operation.INCOME);

        operationRepository.save(operation);
    }

    @Transactional
    public void outcome(Long productId, Integer amount) {
        var product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getQuantity() < amount) {
            throw new RuntimeException("Not enough product in stock");
        }

        product.setQuantity(product.getQuantity() - amount);

        WarehouseOperation operation = new WarehouseOperation();
        operation.setProduct(product);
        operation.setAmount(amount);
        operation.setType(Operation.OUTCOME);

        operationRepository.save(operation);
    }
}
