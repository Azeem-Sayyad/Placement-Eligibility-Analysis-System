package placement;

public aspect NotificationAspect {
    pointcut eligibilityCheck(Student s) :
        execution(void PlacementService.checkEligibility(Student)) && args(s);

    after(Student s) throwing(NotEligibleException e) : eligibilityCheck(s) {
        System.out.println("[NOTIFICATION] Dear " + s.getName()
            + ", you are not eligible: " + e.getMessage());
    }
}