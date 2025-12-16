package engine.core;

import engine.entities.Employee;

public abstract class Evaluator {
	public final void evaluate(Employee e) {
        preProcess(e);
        compute(e);
        postProcess(e);
    }

    protected abstract void preProcess(Employee e);
    protected abstract void compute(Employee e);
    protected abstract void postProcess(Employee e);
}
