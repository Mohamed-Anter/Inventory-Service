package com.example.inventory.service;

import com.example.inventory.entity.Dealer;
import com.example.inventory.entity.Vehicle;
import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.exception.TenantAccessException;
import com.example.inventory.repository.DealerRepository;
import com.example.inventory.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final DealerRepository dealerRepository;

    public VehicleService(VehicleRepository vehicleRepository, DealerRepository dealerRepository) {
        this.vehicleRepository = vehicleRepository;
        this.dealerRepository = dealerRepository;
    }

    public Vehicle createVehicle(Vehicle vehicle, String tenantId) {
        Dealer dealer = dealerRepository.findById(vehicle.getDealer().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));
        if (!dealer.getTenantId().equals(tenantId)) {
            throw new TenantAccessException("Access denied for this tenant");
        }
        vehicle.setTenantId(tenantId);
        vehicle.setDealer(dealer);
        return vehicleRepository.save(vehicle);
    }
    public List<Vehicle> getAllVehicles(String tenantId) {
        return vehicleRepository.findByTenantId(tenantId);
    }


    public Vehicle getVehicleById(UUID id, String tenantId) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));
        if (!vehicle.getTenantId().equals(tenantId)) {
            throw new TenantAccessException("Access denied for this tenant");
        }
        return vehicle;
    }

    public List<Vehicle> getVehiclesBySubscription(String tenantId, Dealer.SubscriptionType subscriptionType) {
        List<Vehicle> vehicles = vehicleRepository.findByTenantId(tenantId);
        if (subscriptionType != null) {
            vehicles = vehicles.stream()
                    .filter(v -> v.getDealer().getSubscriptionType() == subscriptionType)
                    .collect(Collectors.toList());
        }
        return vehicles;
    }

    public Vehicle updateVehicle(UUID id, String tenantId, Vehicle updatedVehicle) {
        Vehicle existing = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));
        if (!existing.getTenantId().equals(tenantId)) {
            throw new TenantAccessException("Access denied for this tenant");
        }
        if (updatedVehicle.getModel() != null) existing.setModel(updatedVehicle.getModel());
        if (updatedVehicle.getPrice() != null) existing.setPrice(updatedVehicle.getPrice());
        if (updatedVehicle.getStatus() != null) existing.setStatus(updatedVehicle.getStatus());
        return vehicleRepository.save(existing);
    }

    public void deleteVehicle(UUID id, String tenantId) {
        Vehicle existing = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));
        if (!existing.getTenantId().equals(tenantId)) {
            throw new TenantAccessException("Access denied for this tenant");
        }
        vehicleRepository.delete(existing);
    }
}
