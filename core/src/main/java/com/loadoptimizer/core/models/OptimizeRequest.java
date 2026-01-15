package com.loadoptimizer.core.models;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import java.util.List;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@Data
public class OptimizeRequest {
    @NotNull(message = "Truck details cannot be null")
    public Truck truck;
    @NotNull(message = "Orders cannot be null")
    public List<Order> orders;
}
