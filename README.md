# SmartLoad Optimization API

## Technologies Used

• Java 21  
• Spring Boot 3  
• Spring Data Redis  
• Spring Validation  
• Spring Actuator  
• Redis 7  
• Docker & Docker Compose  
• Jackson (JSON serialization)  
• Micrometer Metrics  

## How to run

```bash
git clone https://github.com/harsh684/SmartLoad-Optimizer.git
cd core
docker compose up --build
# → Service will be available at http://localhost:8080
# → Redis cache will start automatically via docker-compose.
```

## Health Check

```bash
curl http://localhost:8080/actuator/health

# → Check api metrics (response time, total time etc)
http://localhost:8080/actuator/metrics/http.server.requests?tag=uri:/api/v1/load-optimizer/optimize 
```

## Example Request

```bash
curl --location 'http://localhost:8080/api/v1/load-optimizer/optimize' \
--header 'Content-Type: application/json' \
--data '{
  "truck": {
    "id": "truck-123",
    "max_weight_lbs": 44000,
    "max_volume_cuft": 3000
  },
  "orders": [
    { "id": "ord-001", "payout_cents": 250000, "weight_lbs": 18000, "volume_cuft": 1200, "origin": "Los Angeles, CA", "destination": "Dallas, TX", "pickup_date": "2025-12-05", "delivery_date": "2025-12-09", "is_hazmat": false },
    { "id": "ord-002", "payout_cents": 180000, "weight_lbs": 12000, "volume_cuft": 900,  "origin": "Los Angeles, CA", "destination": "Dallas, TX", "pickup_date": "2025-12-04", "delivery_date": "2025-12-10", "is_hazmat": false },
    { "id": "ord-003", "payout_cents": 320000, "weight_lbs": 30000, "volume_cuft": 1800, "origin": "Los Angeles, CA", "destination": "Dallas, TX", "pickup_date": "2025-12-06", "delivery_date": "2025-12-08", "is_hazmat": true },

    { "id": "ord-004", "payout_cents": 90000,  "weight_lbs": 6000,  "volume_cuft": 400,  "origin": "Los Angeles, CA", "destination": "Dallas, TX", "pickup_date": "2025-12-03", "delivery_date": "2025-12-07", "is_hazmat": false },
    { "id": "ord-005", "payout_cents": 110000, "weight_lbs": 7000,  "volume_cuft": 500,  "origin": "Los Angeles, CA", "destination": "Dallas, TX", "pickup_date": "2025-12-02", "delivery_date": "2025-12-06", "is_hazmat": false },
    { "id": "ord-006", "payout_cents": 95000,  "weight_lbs": 5000,  "volume_cuft": 350,  "origin": "Los Angeles, CA", "destination": "Dallas, TX", "pickup_date": "2025-12-01", "delivery_date": "2025-12-05", "is_hazmat": false },
    { "id": "ord-007", "payout_cents": 130000, "weight_lbs": 8000,  "volume_cuft": 600,  "origin": "Los Angeles, CA", "destination": "Dallas, TX", "pickup_date": "2025-12-03", "delivery_date": "2025-12-08", "is_hazmat": false },
    { "id": "ord-008", "payout_cents": 140000, "weight_lbs": 9000,  "volume_cuft": 650,  "origin": "Los Angeles, CA", "destination": "Dallas, TX", "pickup_date": "2025-12-04", "delivery_date": "2025-12-09", "is_hazmat": false },
    { "id": "ord-009", "payout_cents": 160000, "weight_lbs": 10000, "volume_cuft": 700,  "origin": "Los Angeles, CA", "destination": "Dallas, TX", "pickup_date": "2025-12-05", "delivery_date": "2025-12-10", "is_hazmat": false },
    { "id": "ord-010", "payout_cents": 170000, "weight_lbs": 11000, "volume_cuft": 750,  "origin": "Los Angeles, CA", "destination": "Dallas, TX", "pickup_date": "2025-12-06", "delivery_date": "2025-12-11", "is_hazmat": false },

    { "id": "ord-011", "payout_cents": 200000, "weight_lbs": 14000, "volume_cuft": 950,  "origin": "Los Angeles, CA", "destination": "Dallas, TX", "pickup_date": "2025-12-07", "delivery_date": "2025-12-12", "is_hazmat": false },
    { "id": "ord-012", "payout_cents": 210000, "weight_lbs": 15000, "volume_cuft": 1000, "origin": "Los Angeles, CA", "destination": "Dallas, TX", "pickup_date": "2025-12-08", "delivery_date": "2025-12-13", "is_hazmat": false },
    { "id": "ord-013", "payout_cents": 220000, "weight_lbs": 16000, "volume_cuft": 1100, "origin": "Los Angeles, CA", "destination": "Dallas, TX", "pickup_date": "2025-12-09", "delivery_date": "2025-12-14", "is_hazmat": false }
  ]
}
'
```

## Example Output

```bash
{
    "truckId": "truck-123",
    "selectedOrderIds": [
        "ord-010",
        "ord-002",
        "ord-004",
        "ord-011"
    ],
    "totalPayoutCents": 640000,
    "totalWeightLbs": 43000,
    "totalVolumeCuft": 3000,
    "utilizationWeightPercent": 97.73,
    "utilizationVolumePercent": 100.0
}
```

## Error responses

No Orders Found Exception → No orders found, Status code 400  
No Feasible combination Exception → No feasible combination	for given truck capacity, Status code 400  
Order Exception (>22) → Too Many Orders, Status code 400  

## Optimization Strategy

• Recursive Branch-and-Bound knapsack  
• Greedy upper-bound pruning  
• Hazmat isolation  
• Route compatibility enforcement  
• Redis in-memory caching (5 minute TTL)  
