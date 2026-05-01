package org.simcard.dto;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.simcard.model.Operator;
import org.simcard.model.Status;
import org.simcard.model.Type;

@Data
public class SimcardDto {

    private Long id;

    @Pattern(regexp = "^09\\d{9}$" , message = "شماره تلفن عددی 11 رقمی و مانند: 09123568792 می باشد.")
    private String phonenumber;

    private Operator operator;

    private Type simType;

    private Long price;

    private Status status;

    private Boolean stocked;
}
