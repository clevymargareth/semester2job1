package semester2job1;

import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String[] courses = new String[8];
        double[] score = new double[8];
        String[] letterGrade = new String[8];
        double[] gradePoint = new double[8];
        
        System.out.println("Program to Calculate Semester GPA");
        System.out.println("=================================");
        
        System.out.print("Enter numerical score for Pancasila: ");
        courses[0] = "Pancasila";
        score[0] = input.nextDouble();
        
        System.out.print("Enter numerical score for Information Technology Concepts: ");
        courses[1] = "Information Technology Concepts";
        score[1] = input.nextDouble();
        
        System.out.print("Enter numerical score for Critical Thinking and Problem Solving: ");
        courses[2] = "Critical Thinking and Problem Solving";
        score[2] = input.nextDouble();
        
        System.out.print("Enter numerical score for Basic Mathematics: ");
        courses[3] = "Basic Mathematics";
        score[3] = input.nextDouble();
        
        System.out.print("Enter numerical score for English: ");
        courses[4] = "English";
        score[4] = input.nextDouble();
        
        System.out.print("Enter numerical score for Basic Programming: ");
        courses[5] = "Basic Programming";
        score[5] = input.nextDouble();
        
        System.out.print("Enter numerical score for Basic Programming Practicum: ");
        courses[6] = "Basic Programming Practicum";
        score[6] = input.nextDouble();
        
        System.out.print("Enter numerical score for Occupational Health and Safety: ");
        courses[7] = "Occupational Health and Safety";
        score[7] = input.nextDouble();
        
        for (int i = 0; i < 8; i++) {
            double nilai = score[i];
            
            if (nilai >= 80 && nilai <= 100) {
                letterGrade[i] = "A";
                gradePoint[i] = 4.00;
            } else if (nilai >= 73 && nilai < 80) {
                letterGrade[i] = "B+";
                gradePoint[i] = 3.50;
            } else if (nilai >= 65 && nilai < 73) {
                letterGrade[i] = "B";
                gradePoint[i] = 3.00;
            } else if (nilai >= 60 && nilai < 65) {
                letterGrade[i] = "C+";
                gradePoint[i] = 2.50;
            } else if (nilai >= 50 && nilai < 60) {
                letterGrade[i] = "C";
                gradePoint[i] = 2.00;
            } else if (nilai >= 39 && nilai < 50) {
                letterGrade[i] = "D";
                gradePoint[i] = 1.00;
            } else {
                letterGrade[i] = "E";
                gradePoint[i] = 0.00;
            }
        }
        
        System.out.println("\nGrade Conversion Results");
        System.out.println("==========================\n");
       
        System.out.println(" Course                               Numerical Score  Letter Grade  Grade Point ");
        
        double totalGradePoints = 0;
        int totalCourses = 8;
        
        for (int i = 0; i < 8; i++) {
            System.out.printf(" %-36s  %15.2f  %-12s  %11.2f \n", 
                courses[i], score[i], letterGrade[i], gradePoint[i]);
            totalGradePoints += gradePoint[i];
        }
        
        double gpa = totalGradePoints / totalCourses;
        
        System.out.printf("\nGPA : %.2f\n", gpa);
        
        input.close();
    }
}