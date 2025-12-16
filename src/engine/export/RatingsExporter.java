package engine.export;

import java.io.*;
import java.util.List;
import engine.entities.Employee;

public class RatingsExporter implements Exporter {

    @Override
    public void export(List<Employee> employees) throws Exception {
        try (PrintWriter pw = new PrintWriter(new File("ratings.csv"))) {
            pw.println("id,score,normalized");
            for (Employee e : employees) {
                pw.println(e.getId() + "," + e.getScore() + "," + e.getNormalizedScore());
            }
        }
    }

}
