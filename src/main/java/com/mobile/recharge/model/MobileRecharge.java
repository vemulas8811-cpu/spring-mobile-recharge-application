package com.mobile.recharge.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MobileRecharge {

    @NotNull(message = "Recharge ID is required")
    @Positive(message = "Recharge ID must be positive")
    private Integer rechargeId;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "[0-9]{10}",message = "Mobile number must contain 10 digits")
    private String mobileNumber;

    @NotBlank(message = "Operator is required")
    private String operator;

    @NotNull(message = "Amount is required")
    @Min(value = 10, message = "Minimum recharge amount is 10")
    private Double amount;

    @NotBlank(message = "Plan type is required")
    private String planType;

}