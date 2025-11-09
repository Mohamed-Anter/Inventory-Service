package com.example.inventory.service;

import com.example.inventory.entity.Dealer;
import com.example.inventory.repository.DealerRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AdminService {

    private final DealerRepository dealerRepository;

    public AdminService(DealerRepository dealerRepository) {
        this.dealerRepository = dealerRepository;
    }

    public Map<Dealer.SubscriptionType, Long> countDealersBySubscription(String tenantId) {
        List<Dealer> dealers = dealerRepository.findByTenantId(tenantId);
        Map<Dealer.SubscriptionType, Long> counts = new HashMap<>();
        counts.put(Dealer.SubscriptionType.BASIC,
                dealers.stream().filter(d -> d.getSubscriptionType() == Dealer.SubscriptionType.BASIC).count());
        counts.put(Dealer.SubscriptionType.PREMIUM,
                dealers.stream().filter(d -> d.getSubscriptionType() == Dealer.SubscriptionType.PREMIUM).count());
        return counts;
    }
}
