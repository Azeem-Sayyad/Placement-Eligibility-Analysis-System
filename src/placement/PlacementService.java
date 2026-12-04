package placement;

public class PlacementService {
    public void checkEligibility(Student s) throws NotEligibleException {
        StringBuilder r = new StringBuilder();
        if (s.getCgpa() < 6.5)       r.append("CGPA below 6.5; ");
        if (s.getAttendance() < 75)  r.append("Attendance below 75%; ");
        if (s.getBacklogs() > 0)     r.append("Active backlogs; ");
        if (s.getSkillScore() < 60)  r.append("Skill score below 60; ");
        if (r.length() > 0) throw new NotEligibleException(r.toString());
        System.out.println(s.getName() + " is ELIGIBLE for placements.");
    }
}