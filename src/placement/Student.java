package placement;

public class Student {
    private final String name;
    private final double cgpa;
    private final int attendance, backlogs, skillScore;

    public Student(String name, double cgpa, int attendance, int backlogs, int skillScore) {
        if (cgpa < 0 || cgpa > 10 || attendance < 0 || attendance > 100
                || backlogs < 0 || skillScore < 0 || skillScore > 100)
            throw new IllegalArgumentException("Invalid input: CGPA 0-10, attendance/skill 0-100, backlogs >= 0");
        this.name = name; this.cgpa = cgpa; this.attendance = attendance;
        this.backlogs = backlogs; this.skillScore = skillScore;
    }
    public String getName() { return name; }
    public double getCgpa() { return cgpa; }
    public int getAttendance() { return attendance; }
    public int getBacklogs() { return backlogs; }
    public int getSkillScore() { return skillScore; }
}