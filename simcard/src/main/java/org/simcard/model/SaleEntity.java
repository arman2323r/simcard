package org.simcard.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity(name = "SaleEntity")
@Table(name = "sale")
public class SaleEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(name = "sale_date",updatable = false)
    private LocalDate SaleDate;

    @Column(name = "total_price")
    private Long totalPrice;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(table="SALE_SIMCARD" , name = "sale_id")
    private List<SimcardEntity> simcards;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private CustomerEntity customer;
}

