package engine.export;

import java.util.List;
import engine.entities.Employee;

public interface Exporter {
	void export(List<Employee> employees) throws Exception;
}
