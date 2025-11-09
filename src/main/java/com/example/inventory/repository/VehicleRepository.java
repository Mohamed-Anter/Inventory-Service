package com.example.inventory.repository;

import com.example.inventory.entity.Vehicle;
import com.example.inventory.entity.Vehicle.VehicleStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, UUID> {

    // Get all vehicles that belong to a specific tenant
    List<Vehicle> findByTenantId(String tenantId);

    // Get vehicles with filters: model, status, price range, etc.
    List<Vehicle> findByTenantIdAndModelContainingIgnoreCaseAndStatusAndPriceBetween(
            String tenantId, String model, VehicleStatus status, BigDecimal minPrice, BigDecimal maxPrice);

    // Optional: find vehicle by ID and tenant to prevent cross-tenant access
    Vehicle findByIdAndTenantId(UUID id, String tenantId);
    List<Vehicle> findAllByTenantId(String tenantId);

}
