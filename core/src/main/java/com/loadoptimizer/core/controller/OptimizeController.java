package com.loadoptimizer.core.controller;

import com.loadoptimizer.core.exception.NoFeasibleCombinationException;
import com.loadoptimizer.core.exception.NoOrdersFoundException;
import com.loadoptimizer.core.exception.OrderException;
import com.loadoptimizer.core.models.OptimizeRequest;
import com.loadoptimizer.core.models.OptimizeResponse;
import com.loadoptimizer.core.service.OptimizerService;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/load-optimizer")
public class OptimizeController {

    private final OptimizerService service;

    public OptimizeController(OptimizerService service) {
        this.service = service;
    }

//    Deterministic content-hash request caching
    @PostMapping("/optimize")
    @Cacheable(value="optimizer-cache", key="#req.hashCode()")
    public OptimizeResponse optimize(@Validated({Default.class}) @RequestBody OptimizeRequest req)
            throws OrderException, NoFeasibleCombinationException, NoOrdersFoundException {
        if (req.getOrders().size() > 22)
            throw new OrderException("Too many orders");
        return service.optimize(req);
    }
}

