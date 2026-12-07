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


/*
-- ==========================================
-- PLACEMENT ELIGIBILITY ANALYSIS SYSTEM
-- DATABASE SETUP
-- ==========================================

-- 1. Create Database

CREATE DATABASE IF NOT EXISTS placement_db;

USE placement_db;


-- ==========================================
-- 2. Create Students Table
-- ==========================================

CREATE TABLE IF NOT EXISTS students (

    student_id INT AUTO_INCREMENT PRIMARY KEY,

    name VARCHAR(100) NOT NULL,

    cgpa DECIMAL(4,2) NOT NULL,

    attendance DECIMAL(5,2) NOT NULL,

    backlogs INT NOT NULL,

    skill_score INT NOT NULL

);


-- ==========================================
-- 3. Create Companies Table
-- ==========================================

CREATE TABLE IF NOT EXISTS companies (

    company_id INT AUTO_INCREMENT PRIMARY KEY,

    company_name VARCHAR(150) NOT NULL,

    min_cgpa DECIMAL(4,2) NOT NULL,

    min_attendance DECIMAL(5,2) NOT NULL,

    max_backlogs INT NOT NULL,

    min_skill_score INT NOT NULL

);


-- ==========================================
-- 4. Insert Sample Students
-- ==========================================

INSERT INTO students
(name, cgpa, attendance, backlogs, skill_score)
VALUES
('Pranav', 9.25, 75, 0, 5),
('Rahul', 8.50, 85, 0, 85),
('Amit', 6.20, 70, 1, 55),
('Sneha', 9.00, 92, 0, 95),
('Priya', 7.50, 80, 0, 70);


-- ==========================================
-- 5. Insert Sample Companies
-- ==========================================

INSERT INTO companies
(company_name, min_cgpa, min_attendance,
 max_backlogs, min_skill_score)
VALUES
('TCS', 6.50, 75, 0, 60),
('Infosys', 7.00, 75, 0, 70),
('Google', 8.00, 85, 0, 90);


-- ==========================================
-- 6. Create Eligibility View
-- ==========================================

CREATE OR REPLACE VIEW student_company_eligibility AS

SELECT

    s.student_id,

    s.name AS student_name,

    c.company_name,

    CASE

        WHEN s.cgpa >= c.min_cgpa
         AND s.attendance >= c.min_attendance
         AND s.backlogs <= c.max_backlogs
         AND s.skill_score >= c.min_skill_score

        THEN 'Eligible'

        ELSE 'Not Eligible'

    END AS eligibility_status

FROM students s

CROSS JOIN companies c;


-- ==========================================
-- 7. Verify Database
-- ==========================================

SHOW TABLES;

SELECT * FROM students;

SELECT * FROM companies;

SELECT * FROM student_company_eligibility;
*/