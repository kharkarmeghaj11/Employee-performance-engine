package engine.policy;

import java.util.List;
import engine.entities.KpiRecord;

public interface WeightingPolicy {
	double computeScore(List<KpiRecord> kpis);
}
