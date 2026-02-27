package org.simcard.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class CustomerDto {

    private Long id;

    @Pattern(regexp = "^[a-zA-Z\\s]{3,25}$",message = "Invalid FirstName")
    private String firstName;

    @Pattern(regexp = "^[a-zA-Z\\s]{3,40}$",message = "Invalid LastName")
    private String lastName;

    @Pattern(regexp = "^\\d{10}$",message = "کد ملی عبارتی عددی و 10 رقمی می باشد.")
    private String nationalCode;

    @Pattern(regexp ="^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$",message = "فرمت ایمیل اشتباه است.")
    private String email;
}
