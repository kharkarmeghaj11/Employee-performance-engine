package engine.policy;

import java.util.List;
import engine.entities.KpiRecord;

public class LinearWeights implements WeightingPolicy {

    @Override
    public double computeScore(List<KpiRecord> kpis) {
        return kpis.stream()
                .mapToDouble(k -> k.getValue() * k.getWeight())
                .sum();
    }

}
