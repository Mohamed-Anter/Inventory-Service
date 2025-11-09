package com.example.inventory.config;

import com.example.inventory.entity.Dealer;
import com.example.inventory.entity.Vehicle;
import com.example.inventory.repository.DealerRepository;
import com.example.inventory.repository.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.UUID;

@Component
public class DataSeeder implements CommandLineRunner {

    private final DealerRepository dealerRepository;
    private final VehicleRepository vehicleRepository;

    public DataSeeder(DealerRepository dealerRepository, VehicleRepository vehicleRepository){
        this.dealerRepository = dealerRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if(dealerRepository.count()>0) return;

        Dealer d1 = new Dealer(UUID.randomUUID(),"tenant1","Ahmed Dealer","ahmed@example.com",Dealer.SubscriptionType.BASIC);
        Dealer d2 = new Dealer(UUID.randomUUID(),"tenant1","Sara Dealer","sara@example.com",Dealer.SubscriptionType.PREMIUM);
        dealerRepository.saveAll(Arrays.asList(d1,d2));

        Vehicle v1 = new Vehicle(UUID.randomUUID(),"tenant1",d1,"Toyota Corolla",BigDecimal.valueOf(20000),Vehicle.VehicleStatus.AVAILABLE);
        Vehicle v2 = new Vehicle(UUID.randomUUID(),"tenant1",d1,"Honda Civic",BigDecimal.valueOf(22000),Vehicle.VehicleStatus.AVAILABLE);
        Vehicle v3 = new Vehicle(UUID.randomUUID(),"tenant1",d2,"BMW X5",BigDecimal.valueOf(50000),Vehicle.VehicleStatus.AVAILABLE);
        vehicleRepository.saveAll(Arrays.asList(v1,v2,v3));

        System.out.println("Seed data created: 2 Dealers, 3 Vehicles");
    }
}
