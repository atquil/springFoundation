package com.atquil.springfoundation._8_validation;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.YearMonth;

/**
 * @author atquil
 */
@Data
public class PaymentRequestDto {
    @NotBlank(message = "Cardholder name is mandatory")
    @Size(max = 100, message = "Cardholder name must be less than 100 characters")
    private String cardholderName;

    @NotBlank(message = "Card number is mandatory")
    @Pattern(regexp = "^[0-9]{16}$", message = "Card number must be 16 digits")
    // Alternatively, use @CreditCardNumber (less strict, more forgiving)
    private String cardNumber;

    @NotNull(message = "Expiry date is mandatory")
    @Future(message = "Card must not be expired")
    private YearMonth expiryDate;

    @NotBlank(message = "CVV is mandatory")
    @Pattern(regexp = "^[0-9]{3,4}$", message = "CVV must be 3 or 4 digits")
    private String cvv;

    @NotNull(message = "Amount is mandatory")
    @Positive(message = "Amount must be greater than zero")
    @Digits(integer = 6, fraction = 2, message = "Amount must have up to 6 integer and 2 fraction digits")
    private BigDecimal amount;

    @NotNull(message = "Currency is mandatory")
    @Size(min = 3, max = 3, message = "Currency must be a 3-letter ISO code (e.g., USD)")
    private String currency;
}
