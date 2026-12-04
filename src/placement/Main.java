package placement;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Name: ");          String name = sc.nextLine();
            System.out.print("CGPA: ");          double cgpa = sc.nextDouble();
            System.out.print("Attendance %: ");  int att = sc.nextInt();
            System.out.print("Backlogs: ");      int bl = sc.nextInt();
            System.out.print("Skill score: ");   int skill = sc.nextInt();

            new PlacementService().checkEligibility(new Student(name, cgpa, att, bl, skill));
        } catch (InputMismatchException e) {
            System.out.println("Error: please enter numbers where required.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NotEligibleException e) {
            // Notification already sent by the aspect; just log the outcome.
            System.out.println("Result: NOT ELIGIBLE.");
        }
    }
}