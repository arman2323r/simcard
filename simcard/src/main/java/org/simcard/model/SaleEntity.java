package org.simcard.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity(name = "SaleEntity")
@Table(name = "sale")
public class SaleEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(name = "sale_date",updatable = false)
    private LocalDate SaleDate;

    @Column(name = "price")
    private Long finalprice;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "simcard_id")
    private SimcardEntity simcard;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private CustomerEntity customer;
}

