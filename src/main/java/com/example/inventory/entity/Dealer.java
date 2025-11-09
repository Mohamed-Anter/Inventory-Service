package com.example.inventory.entity;

import jakarta.persistence.*;
import lombok.*; // to use @Data, @NoArgsConstructor, etc.

import java.util.UUID;
@com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

@Entity // this tells JPA to create a table for this class
@Table(name = "dealers")
@Data // Lombok generates getters/setters/toString automatically
@NoArgsConstructor
@AllArgsConstructor
public class Dealer {

    @Id
    @GeneratedValue // generate ID automatically
    private UUID id;

    // Each dealer belongs to a tenant (company or organization)
    @Column(nullable = false)
    private String tenantId;

    // Dealer basic info
    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    // BASIC or PREMIUM subscription type
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SubscriptionType subscriptionType;

    // Enum for dealer subscription types
    public enum SubscriptionType {
        BASIC, PREMIUM
    }
}
