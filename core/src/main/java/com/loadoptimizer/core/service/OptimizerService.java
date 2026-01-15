package com.loadoptimizer.core.service;

import com.loadoptimizer.core.exception.NoFeasibleCombinationException;
import com.loadoptimizer.core.exception.NoOrdersFoundException;
import com.loadoptimizer.core.exception.OrderException;
import com.loadoptimizer.core.models.OptimizeRequest;
import com.loadoptimizer.core.models.OptimizeResponse;
import com.loadoptimizer.core.models.Order;
import com.loadoptimizer.core.models.Truck;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OptimizerService {

    private long bestPay;
    private int bestMask;
    private List<Order> orders;
    private Truck truck;

    public OptimizeResponse optimize(OptimizeRequest req) throws NoFeasibleCombinationException, NoOrdersFoundException {

        List<Order> base = filterRoute(req.getOrders());
        Result haz = solve(base.stream().filter(Order::isHazmat).toList(), req.getTruck());
        Result non = solve(base.stream().filter(o -> !o.isHazmat()).toList(), req.getTruck());

        Result best = haz.payout > non.payout ? haz : non;

        if (best.mask == 0) {
            throw new NoFeasibleCombinationException("No feasible combination exists for the given truck capacity");
        }


        return build(best, req.getTruck());
    }

    private List<Order> filterRoute(List<Order> orders) throws NoOrdersFoundException {
        if (orders.isEmpty()) {
            throw new NoOrdersFoundException("No orders found");
        }
        String o = orders.get(0).origin;
        String d = orders.get(0).destination;
        return orders.stream().filter(x -> x.origin.equals(o) && x.destination.equals(d)).toList();
    }

//    Recursive backtracking with pruning used (Branch-&-Bound knapsack)
    private Result solve(List<Order> input, Truck t) {
        this.truck = t;
        this.orders = input.stream()
                .sorted((a, b) -> Double.compare(
                        (double) b.payoutCents / b.weightLbs,
                        (double) a.payoutCents / a.weightLbs))
                .toList();

        bestPay = 0;
        bestMask = 0;

        dfs(0, 0, 0, 0, 0);

        return new Result(bestMask, bestPay, orders);
    }

    private void dfs(int i, long w, long v, long p, int mask) {

        if (w > truck.maxWeightLbs || v > truck.maxVolumeCuft) return;

        if (p > bestPay) {
            bestPay = p;
            bestMask = mask;
        }

        if (i == orders.size()) return;

        long bound = p + greedyBound(i, truck.maxWeightLbs - w, truck.maxVolumeCuft - v);
        if (bound <= bestPay) return;

        // skip
        dfs(i + 1, w, v, p, mask);

        // take
        Order o = orders.get(i);
        dfs(i + 1,
                w + o.weightLbs,
                v + o.volumeCuft,
                p + o.payoutCents,
                mask | (1 << i));
    }

    private long greedyBound(int idx, long remW, long remV) {
        long sum = 0;
        for (int i = idx; i < orders.size(); i++) {
            Order o = orders.get(i);
            if (o.weightLbs <= remW && o.volumeCuft <= remV) {
                remW -= o.weightLbs;
                remV -= o.volumeCuft;
                sum += o.payoutCents;
            } else break;
        }
        return sum;
    }

    private OptimizeResponse build(Result r, Truck t) {
        long w=0,v=0; List<String> ids=new ArrayList<>();
        for(int i=0;i<r.orders.size();i++)
            if((r.mask&(1L<<i))!=0){
                Order o=r.orders.get(i);
                ids.add(o.id); w+=o.weightLbs; v+=o.volumeCuft;
            }
        return OptimizeResponse.builder()
                .truckId(t.id).selectedOrderIds(ids)
                .totalPayoutCents(r.payout)
                .totalWeightLbs(w).totalVolumeCuft(v)
                .utilizationWeightPercent(round(w*100.0/t.maxWeightLbs))
                .utilizationVolumePercent(round(v*100.0/t.maxVolumeCuft))
                .build();
    }

    private double round(double v){ return Math.round(v*100.0)/100.0; }

    record Result(long mask,long payout,List<Order> orders){}
}

