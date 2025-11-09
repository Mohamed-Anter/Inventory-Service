package com.example.inventory.service;

import com.example.inventory.entity.Dealer;
import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.exception.TenantAccessException;
import com.example.inventory.repository.DealerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DealerService {

    private final DealerRepository dealerRepository;

    public DealerService(DealerRepository dealerRepository) {
        this.dealerRepository = dealerRepository;
    }

    public Dealer createDealer(Dealer dealer) {
        return dealerRepository.save(dealer);
    }

    public Dealer getDealerById(UUID id, String tenantId) {
        Dealer dealer = dealerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));
        if (!dealer.getTenantId().equals(tenantId)) {
            throw new TenantAccessException("Access denied for this tenant");
        }
        return dealer;
    }

    public List<Dealer> getAllDealers(String tenantId) {
        return dealerRepository.findByTenantId(tenantId);
    }

    public Dealer updateDealer(UUID id, String tenantId, Dealer updatedDealer) {
        Dealer existing = dealerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));
        if (!existing.getTenantId().equals(tenantId)) {
            throw new TenantAccessException("Access denied for this tenant");
        }
        if (updatedDealer.getName() != null) existing.setName(updatedDealer.getName());
        if (updatedDealer.getEmail() != null) existing.setEmail(updatedDealer.getEmail());
        if (updatedDealer.getSubscriptionType() != null) existing.setSubscriptionType(updatedDealer.getSubscriptionType());
        return dealerRepository.save(existing);
    }

    public void deleteDealer(UUID id, String tenantId) {
        Dealer existing = dealerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));
        if (!existing.getTenantId().equals(tenantId)) {
            throw new TenantAccessException("Access denied for this tenant");
        }
        dealerRepository.delete(existing);
    }
}
