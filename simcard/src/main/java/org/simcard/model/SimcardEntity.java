package org.simcard.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name = "SimcardEntity")
@Table(name = "simcard")
public class SimcardEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Pattern(regexp = "^09\\d{9}$" , message = "شماره تلفن عددی 11 رقمی و مانند: 09123568792 می باشد.")
    @Column(name = "phonenumber", length = 11, unique = true , nullable = false)
    private String phonenumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "operetor", columnDefinition = "varchar(12)" , nullable = false)
    private Operator operator;

    @Enumerated(EnumType.STRING)
    @Column(name ="sim_type",columnDefinition = "varchar(8)", nullable = false)
    private Type simType;

    @Column(name = "price")
    @Max(value = 1000000, message = "مبلغ سیمکارت بین 10،000 تا 1،000،000 تومان مجاز می باشد.")
    @Min(value = 10000, message = "مبلغ سیمکارت بین 10،000 تا 1،000،000 تومان مجاز می باشد.")
    private Long price;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", columnDefinition = "varchar(9)",nullable = false)
    private Status status;

    @Column(name = "stock", columnDefinition = "boolean",nullable = false)
    private boolean stocked;
}
