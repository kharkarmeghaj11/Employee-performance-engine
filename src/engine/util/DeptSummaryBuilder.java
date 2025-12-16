package engine.util;

import java.io.*;
import java.util.*;
import engine.entities.Employee;

public class DeptSummaryBuilder {
	public static void build(List<Employee> employees) throws Exception {
        Map<String, Double> avg =
                employees.stream()
                        .collect(
                                java.util.stream.Collectors.groupingBy(
                                        Employee::getDept,
                                        java.util.stream.Collectors.averagingDouble(Employee::getNormalizedScore)
                                )
                        );

        try (PrintWriter pw = new PrintWriter(new File("dept_summary.csv"))) {
            pw.println("dept,avg_score");
            avg.forEach((k, v) -> pw.println(k + "," + v));
        }
    }
}
