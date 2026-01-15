package com.loadoptimizer.core.models;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@Data
public class Truck {
    @NotBlank
    public String id;
    @Min(value = 1,message = "max weight cannot be less than 1") public long maxWeightLbs;
    @Min(value = 1,message = "max volume cannot be less than 1") public long maxVolumeCuft;
}
