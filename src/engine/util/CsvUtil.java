package engine.util;

import java.io.*;
import java.util.*;
import engine.entities.*;

public class CsvUtil {
	public static List<Employee> loadEmployees(String file) throws Exception {
        List<Employee> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            br.readLine(); // header
            while ((line = br.readLine()) != null) {
                String[] t = line.split(",");
                list.add(new Employee(t[0], t[1], Integer.parseInt(t[2])));
            }
        }
        return list;
    }

    public static List<KpiRecord> loadKpis(String file) throws Exception {
        List<KpiRecord> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] t = line.split(",");
                list.add(new KpiRecord(t[0], t[1],
                        Double.parseDouble(t[2]),
                        Double.parseDouble(t[3])));
            }
        }
        return list;
    }
}
