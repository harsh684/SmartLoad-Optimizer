package com.loadoptimizer.core.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OptimizeResponse {
    String truckId;
    List<String> selectedOrderIds;
    long totalPayoutCents;
    long totalWeightLbs;
    long totalVolumeCuft;
    double utilizationWeightPercent;
    double utilizationVolumePercent;
}

