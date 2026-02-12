package org.simcard.dto;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;
import org.simcard.model.CustomerEntity;
import org.simcard.model.SimcardEntity;

import java.time.LocalDate;

@Data
public class SaleDto {
    private Long Id;
    private LocalDate SaleDate;
    private Long finalprice;
    private SimcardEntity simcard;
    private CustomerEntity customer;
}
