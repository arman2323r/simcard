package org.simcard.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity(name = "CustomerEntity")
@Table(name = "customer")
public class CustomerEntity extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Pattern(regexp = "^[a-zA-Z\\s]{3,25}$",message = "Invalid FirstName")
    @Column(name = "first_name",columnDefinition = "varchar(25)", nullable = false)
    private String firstName;

    @Pattern(regexp = "^[a-zA-Z\\s]{3,40}$",message = "Invalid LastName")
    @Column(name = "last_name",columnDefinition ="varchar(40)", nullable = false )
    private String lastName;

    @Pattern(regexp = "^\\d{10}$",message = "کد ملی عبارتی عددی و 10 رقمی می باشد.")
    @Column(name = "national_code", length = 10, unique = true , nullable = false)
    private String nationalCode;

    @Pattern(regexp ="^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$",message = "فرمت ایمیل اشتباه است.")
    @Column(name = "email", length = 100 , nullable = true)
    private String email;
}
