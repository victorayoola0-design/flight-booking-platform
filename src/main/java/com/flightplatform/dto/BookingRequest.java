package com.flightplatform.dto;

import jakarta.validation.constraints.Email;
import lombok.*;
import lombok.NonNull;
import jakarta.validation.constraints.NotBlank;


@Data
public class BookingRequest {

        @NotBlank(message = "flight ID is required")
        private String flightId;

        @NotBlank(message = "First name is required")
        private String passengerFirstName;

        @NotBlank(message = "Last name is required")
        private String lastName;

        @NotBlank(message = "email is required")
        @Email(message = "email must be valid")
        private String email;

        @NotBlank(message = "Phone number is required")
        private String passengerPhone;

        @NotBlank(message = "Passport number is required")
        private String passPortNumber;


}
