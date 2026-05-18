package com.supply_chain_management.supplier_management_service.service;

import java.util.List;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import com.supply_chain_management.supplier_management_service.dto.SupplierResponse;
import com.supply_chain_management.supplier_management_service.dto.SupplierDetailsResponse;
import com.supply_chain_management.supplier_management_service.dto.SupplierDetailsResponse.ItemDetails;

@Service
public class SupplierService {
    @Autowired
    private RestTemplate restTemplate;

    private final String userAuthServiceUrl = "http://localhost:8080/auth/";
    private final String inventoryServiceUrl = "http://localhost:8081/inventory/";

    public SupplierDetailsResponse getSupplierDetails() {
        String supplierUrl = userAuthServiceUrl + "supplier";
        ResponseEntity<SupplierResponse> supplierResponseEntity = restTemplate.exchange(
                supplierUrl,
                HttpMethod.GET,
                null,
                SupplierResponse.class
        );
        SupplierResponse supplier = supplierResponseEntity.getBody();
        if (supplier == null) {
            throw new RuntimeException("Supplier not found");
        }

        String itemsUrl = inventoryServiceUrl + "item";
        ResponseEntity<List<ItemDetails>> itemsResponseEntity = restTemplate.exchange(
                itemsUrl,
                HttpMethod.GET,
                null,
                (Class<List<ItemDetails>>) (Object) List.class
        );
        List<ItemDetails> items = itemsResponseEntity.getBody();
        return new SupplierDetailsResponse(supplier.getEmail(), items);
    }
}
