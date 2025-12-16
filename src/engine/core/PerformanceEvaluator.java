package engine.core;

import java.util.List;
import engine.entities.Employee;
import engine.entities.KpiRecord;
import engine.policy.WeightingPolicy;

public class PerformanceEvaluator extends Evaluator {

    private List<KpiRecord> kpis;
    private WeightingPolicy policy;

    public PerformanceEvaluator(List<KpiRecord> kpis, WeightingPolicy policy) {
        this.kpis = kpis;
        this.policy = policy;
    }

    @Override
    protected void preProcess(Employee e) {}

    @Override
    protected void compute(Employee e) {
        e.setScore(policy.computeScore(kpis));
    }

    @Override
    protected void postProcess(Employee e) {}

}
