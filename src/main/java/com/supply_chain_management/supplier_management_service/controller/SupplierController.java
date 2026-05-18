package com.supply_chain_management.supplier_management_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.supply_chain_management.supplier_management_service.service.SupplierService;
import com.supply_chain_management.supplier_management_service.dto.SupplierDetailsResponse;

@RestController
@RequestMapping("/supplier")
@RequiredArgsConstructor
public class SupplierController {
    private final SupplierService supplierService;

    @GetMapping("/details")
    public ResponseEntity<SupplierDetailsResponse> getSupplierDetails() {
        SupplierDetailsResponse response = supplierService.getSupplierDetails();
        return ResponseEntity.ok(response);
    }
}
