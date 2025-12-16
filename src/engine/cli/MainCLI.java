package engine.cli;

import java.util.*;
import java.util.stream.Collectors;

import engine.entities.*;
import engine.policy.*;
import engine.core.*;
import engine.util.*;
import engine.export.*;


public class MainCLI {
	static List<Employee> employees;
    static List<KpiRecord> kpis;

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("> ");
            String cmd = sc.nextLine();

            if (cmd.startsWith("load")) {
                String[] t = cmd.split(" ");
                employees = CsvUtil.loadEmployees(t[1]);
                kpis = CsvUtil.loadKpis(t[2]);
                System.out.println("Data loaded");
            }

            else if (cmd.equals("evaluate")) {
                evaluate();
                System.out.println("Evaluation completed");
            }

            else if (cmd.startsWith("top")) {
                int n = Integer.parseInt(cmd.split(" ")[1]);
                employees.stream()
                        .sorted(Comparator.comparing(Employee::getNormalizedScore).reversed())
                        .limit(n)
                        .forEach(e -> System.out.println(e.getId()));
            }

            else if (cmd.equals("export")) {
                new RatingsExporter().export(employees);
                DeptSummaryBuilder.build(employees);
                System.out.println("Export done");
            }

            else if (cmd.equals("exit")) break;
        }
        sc.close();
    }

    private static void evaluate() {
        Map<String, List<KpiRecord>> map =
                kpis.stream().collect(Collectors.groupingBy(KpiRecord::getEmpId));

        WeightingPolicy policy = new LinearWeights();

        for (Employee e : employees) {
            List<KpiRecord> empKpis = map.get(e.getId());
            PerformanceEvaluator pe = new PerformanceEvaluator(empKpis, policy);
            pe.evaluate(e);
        }

        normalizeByDept();
    }

    private static void normalizeByDept() {
        Map<String, List<Employee>> deptMap =
                employees.stream().collect(Collectors.groupingBy(Employee::getDept));

        deptMap.forEach((d, list) -> {
            double min = list.stream().mapToDouble(Employee::getScore).min().orElse(0);
            double max = list.stream().mapToDouble(Employee::getScore).max().orElse(1);

            list.forEach(e ->
                    e.setNormalizedScore((e.getScore() - min) / (max - min))
            );
        });
    }

}
