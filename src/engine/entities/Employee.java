package engine.entities;

public class Employee {
	
	private String id;
    private String dept;
    private int level;
    private double score;
    private double normalizedScore;

    public Employee(String id, String dept, int level) {
        this.id = id;
        this.dept = dept;
        this.level = level;
    }

    public String getId() { return id; }
    public String getDept() { return dept; }
    public int getLevel() { return level; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    public double getNormalizedScore() { return normalizedScore; }
    public void setNormalizedScore(double normalizedScore) {
        this.normalizedScore = normalizedScore;
    }
}
