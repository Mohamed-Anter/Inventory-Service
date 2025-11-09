package com.example.inventory.controller;

import com.example.inventory.entity.Dealer;
import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.exception.TenantAccessException;
import com.example.inventory.service.DealerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/dealers")
public class DealerController {

    private final DealerService dealerService;

    public DealerController(DealerService dealerService) {
        this.dealerService = dealerService;
    }

    @PostMapping
    public ResponseEntity<Dealer> createDealer(@RequestHeader("X-Tenant-Id") String tenantId,
                                               @RequestBody Dealer dealer) {
        dealer.setTenantId(tenantId);
        Dealer created = dealerService.createDealer(dealer);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dealer> getDealer(@RequestHeader("X-Tenant-Id") String tenantId,
                                            @PathVariable UUID id) {
        try {
            Dealer dealer = dealerService.getDealerById(id, tenantId);
            return ResponseEntity.ok(dealer);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (TenantAccessException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }
    }

    @GetMapping
    public List<Dealer> getAllDealers(@RequestHeader("X-Tenant-Id") String tenantId) {
        return dealerService.getAllDealers(tenantId);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Dealer> updateDealer(@RequestHeader("X-Tenant-Id") String tenantId,
                                               @PathVariable UUID id,
                                               @RequestBody Dealer dealer) {
        try {
            Dealer updated = dealerService.updateDealer(id, tenantId, dealer);
            return ResponseEntity.ok(updated);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (TenantAccessException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDealer(@RequestHeader("X-Tenant-Id") String tenantId,
                                             @PathVariable UUID id) {
        try {
            dealerService.deleteDealer(id, tenantId);
            return ResponseEntity.ok().build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (TenantAccessException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
    }

}
