package com.example.inventory.controller;

import com.example.inventory.entity.Dealer;
import com.example.inventory.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/dealers/countBySubscription")
    public ResponseEntity<Map<Dealer.SubscriptionType, Long>> countDealers(
            @RequestHeader("X-Tenant-Id") String tenantId) {
        Map<Dealer.SubscriptionType, Long> counts = adminService.countDealersBySubscription(tenantId);
        return ResponseEntity.ok(counts);
    }
}
