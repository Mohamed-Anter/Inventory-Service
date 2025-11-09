package com.example.inventory.repository;

import com.example.inventory.entity.Dealer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository // this marks the interface as a Spring Data Repository
public interface DealerRepository extends JpaRepository<Dealer, UUID> {

    // Find dealers that belong to a specific tenant
    List<Dealer> findByTenantId(String tenantId);

    // Optional: find dealer by ID and tenant together (to prevent cross-tenant access)
    Dealer findByIdAndTenantId(UUID id, String tenantId);
}
