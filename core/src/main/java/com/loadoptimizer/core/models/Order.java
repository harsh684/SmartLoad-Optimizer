package com.loadoptimizer.core.models;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@Data
public class Order {
    @NotBlank
    public String id;
    @Min(0) public long payoutCents;
    @Min(0) public long weightLbs;
    @Min(0) public long volumeCuft;
    @NotBlank(message = "Origin cannot be blank or null") public String origin;
    @NotBlank(message = "Destination cannot be blank or null") public String destination;
    @NotBlank(message = "Pickup Date cannot be blank or null") public String pickupDate;
    @NotBlank(message = "Delivery Date cannot be blank or null") public String deliveryDate;
    public boolean isHazmat;
}

