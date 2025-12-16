package engine.policy;

import java.util.List;
import engine.entities.KpiRecord;

public class ZScorePolicy implements WeightingPolicy {

    @Override
    public double computeScore(List<KpiRecord> kpis) {
        double mean = kpis.stream().mapToDouble(KpiRecord::getValue).average().orElse(0);
        double std = Math.sqrt(
                kpis.stream()
                    .mapToDouble(k -> Math.pow(k.getValue() - mean, 2))
                    .average()
                    .orElse(1)
        );
        return kpis.stream()
                .mapToDouble(k -> ((k.getValue() - mean) / std) * k.getWeight())
                .sum();
    }

}
