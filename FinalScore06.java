package semester2job1;

import java.util.Scanner;

public class FinalScore06 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        double assignment, quiz, midExam, finalExam, finalscore;
        String letterGrade, status;

        System.out.println("Enter assignment score: ");
        assignment = input.nextDouble();

        System.out.println("Enter quiz score: ");
        quiz = input.nextDouble();

        System.out.println("Enter midExam score: ");
        midExam = input.nextDouble();

        System.out.println("Enter finalExam: ");
        finalExam = input.nextDouble();

        if (assignment < 0 || assignment > 100 ||
            quiz < 0 || quiz > 100 ||
            midExam < 0 || midExam > 100 ||
            finalExam < 0 || finalExam > 100 ){

                System.out.println("Invalid Score !");
                return;
            }    
            finalscore = (0.2 * assignment) + (0.3 * quiz) + (0.3 * midExam) + (0.3 * finalExam);

            if  (finalscore >= 80) {
                letterGrade = "A";
            }   else if (finalscore >= 75) {
                letterGrade = "B+";
            }   else if (finalscore >= 70) {
                letterGrade = "B";
            }   else if (finalscore >= 65) {
                letterGrade = "C+";
            }   else if (finalscore >= 60) {
                letterGrade = "C";
            }   else if (finalscore >= 50) {
                letterGrade = "D";
            }   else {
                letterGrade = "E";
            }      

            if (letterGrade.equals("A") || letterGrade.equals("B+")||
                letterGrade.equals("B") || letterGrade.equals("C+")||
                letterGrade.equals("C")) {
                status = "PASS" ;
            } else {
                status = "NOT PASS" ;
            }
            

            System.out.println("Final Score : " + finalscore);
            System.out.println("Letter Grade: " + letterGrade);
            System.out.println("Status : " + status);
        }
        

                
    }

