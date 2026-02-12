package semester2job1;

import java.util.Scanner;

public class lectureschadule {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Input number of schedules: ");
        int n = Integer.parseInt(sc.nextLine());

        String[][] schedule = new String[n][4];

        inputSchedule(schedule);
        displayAll(schedule);

        System.out.print("\nSearch by day: ");
        String day = sc.nextLine();
        displayByDay(schedule, day);

        System.out.print("\nSearch by course name: ");
        String course = sc.nextLine();
        displayByCourse(schedule, course);
    }

    static void inputSchedule(String[][] s) {
        for (int i = 0; i < s.length; i++) {
            System.out.println("\nSchedule " + (i + 1));
            System.out.print("Course Name : ");
            s[i][0] = sc.nextLine();
            System.out.print("Room        : ");
            s[i][1] = sc.nextLine();
            System.out.print("Day         : ");
            s[i][2] = sc.nextLine();
            System.out.print("Time        : ");
            s[i][3] = sc.nextLine();
        }
    }

    static void displayAll(String[][] s) {
        System.out.println("\n================ ALL LECTURE SCHEDULE ================");
        System.out.printf("%-25s %-15s %-10s %-10s\n",
                "Course", "Room", "Day", "Time");

        for (int i = 0; i < s.length; i++) {
            System.out.printf("%-25s %-15s %-10s %-10s\n",
                    s[i][0], s[i][1], s[i][2], s[i][3]);
        }
    }

    static void displayByDay(String[][] s, String day) {
        System.out.println("\nSchedule on " + day);
        for (int i = 0; i < s.length; i++) {
            if (s[i][2].equalsIgnoreCase(day)) {
                System.out.println(s[i][0] + " - " + s[i][3]);
            }
        }
    }

    static void displayByCourse(String[][] s, String course) {
        System.out.println("\nSchedule for " + course);
        for (int i = 0; i < s.length; i++) {
            if (s[i][0].equalsIgnoreCase(course)) {
                System.out.println("Room : " + s[i][1]);
                System.out.println("Day  : " + s[i][2]);
                System.out.println("Time : " + s[i][3]);
            }
        }
    }
}
