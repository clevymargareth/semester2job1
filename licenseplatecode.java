package semester2job1;

import java.util.Scanner;

public class licenseplatecode {
    public static void main(String[] args) {
        
        char[] CODE = {'A', 'B', 'D', 'E', 'F', 'G', 'H', 'L', 'N', 'T'};
        
        String[][] KOTA = {
            {"A", "BANTEN"},
            {"B", "JAKARTA"},
            {"D", "BANDUNG"},
            {"E", "CIREBON"},
            {"F", "BOGOR"},
            {"G", "PEKALONGAN"},
            {"H", "SEMARANG"},
            {"L", "SURABAYA"},
            {"N", "MALANG"},
            {"T", "TEGAL"}
        };
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("    CAR LICENSE PLATE CODE LOOKUP");
        System.out.println();

        System.out.println(" CODE   CITY        ");
        for (int i = 0; i < CODE.length; i++) {
            System.out.printf("   %c    %-12s \n", CODE[i], KOTA[i][1]);
        }
    

        System.out.print("Enter the license plate code: ");
        char inputCode = input.next().toUpperCase().charAt(0);
        
        System.out.println("              RESULT");

        boolean found = false;
        for (int i = 0; i < CODE.length; i++) {
            if (CODE[i] == inputCode) {
                System.out.println("License Plate Code : " + CODE[i]);
                System.out.println("City Name          : " + KOTA[i][1]);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("License plate code '" + inputCode + "' not found!");
            System.out.println("Valid codes are: A, B, D, E, F, G, H, L, N, T");
        }
        
        System.out.println("=========================================");
        
        input.close();
    }
}