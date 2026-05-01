package org.simcard.dto;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;
import org.simcard.model.CustomerEntity;
import org.simcard.model.SimcardEntity;

import java.time.LocalDate;
import java.util.List;

@Data
public class SaleDto {
    private Long Id;
    private LocalDate SaleDate;
    private Long totalPrice;
    private List<SimcardEntity> simcards;
    private CustomerEntity customer;
}
