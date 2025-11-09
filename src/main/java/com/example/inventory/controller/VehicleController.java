package com.example.inventory.controller;

import com.example.inventory.entity.Dealer;
import com.example.inventory.entity.Vehicle;
import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.exception.TenantAccessException;
import com.example.inventory.service.VehicleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping
    public ResponseEntity<?> createVehicle(@RequestHeader("X-Tenant-Id") String tenantId,
                                           @RequestBody Vehicle vehicle) {
        try {
            Vehicle created = vehicleService.createVehicle(vehicle, tenantId);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (TenantAccessException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getVehicle(@RequestHeader("X-Tenant-Id") String tenantId,
                                        @PathVariable UUID id) {
        try {
            Vehicle vehicle = vehicleService.getVehicleById(id, tenantId);
            return ResponseEntity.ok(vehicle);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (TenantAccessException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        }
    }

    @GetMapping
    public List<Vehicle> getVehicles(@RequestHeader("X-Tenant-Id") String tenantId,
                                     @RequestParam(required = false) Dealer.SubscriptionType subscription) {
        return vehicleService.getVehiclesBySubscription(tenantId, subscription);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updateVehicle(@RequestHeader("X-Tenant-Id") String tenantId,
                                           @PathVariable UUID id,
                                           @RequestBody Vehicle vehicle) {
        try {
            Vehicle updated = vehicleService.updateVehicle(id, tenantId, vehicle);
            return ResponseEntity.ok(updated);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (TenantAccessException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteVehicle(@RequestHeader("X-Tenant-Id") String tenantId,
                                           @PathVariable UUID id) {
        try {
            vehicleService.deleteVehicle(id, tenantId);
            return ResponseEntity.ok().build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (TenantAccessException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        }
    }
}
