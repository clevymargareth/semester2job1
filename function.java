package semester2job1;

import java.util.Scanner;

 public class function {
    
    static final int[] FLOWER_PRICES = {75000, 50000, 60000, 10000};

    static int[][] stock = {
        {10, 5, 15, 7},  
        {6, 11, 9, 12},  
        {2, 10, 10, 5},  
        {5, 7, 12, 9}    
    };
    
    static String[] branchNames = {"RoyalGarden 1", "RoyalGarden 2", "RoyalGarden 3", "RoyalGarden 4"};
    static String[] flowerNames = {"Aglonema", "Yam", "Alocasia", "Rose"};
    
    public static void displayBranchIncome() {
      
        System.out.println("ROYALGARDEN BRANCH INCOME");
        System.out.println("(If All Flowers Are Sold Out)");
        
        System.out.println(" Branch           Total Income            Status      ");
        
        for (int i = 0; i < stock.length; i++) {
            int totalIncome = calculateBranchIncome(i);
        
            String status = getStatus(totalIncome);
            
            System.out.printf(" %-15s  Rp %-18d  %-11s \n", 
                            branchNames[i], totalIncome, status);
        }
        
    }

    public static int calculateBranchIncome(int branchIndex) {
        int total = 0;
        for (int i = 0; i < stock[branchIndex].length; i++) {
            total += stock[branchIndex][i] * FLOWER_PRICES[i];
        }
        return total;
    }
    
    public static String getStatus(int income) {
        if (income > 1500000) {
            return "Very Good";
        } else {
            return "Need Evaluation";
        }
    }

    public static void displayStockDetails() {
        
        System.out.println("ROYALGARDEN STOCK DETAILS");
    
        System.out.print("| Branch          |");
        for (String flower : flowerNames) {
            System.out.printf(" %-10s |", flower);
        }
        System.out.println();
     
        for (int i = 0; i < stock.length; i++) {
            System.out.printf("| %-15s |", branchNames[i]);
            for (int j = 0; j < stock[i].length; j++) {
                System.out.printf(" %-10d |", stock[i][j]);
            }
            System.out.println();
        }
    
        System.out.println("\nFlower Prices:");
        for (int i = 0; i < flowerNames.length; i++) {
            System.out.printf("- %s: Rp %d\n", flowerNames[i], FLOWER_PRICES[i]);
        }
    }
  
    public static void displaySpecificBranchIncome(String branchName) {
       
        System.out.println("SPECIFIC BRANCH INCOME");
      
        boolean found = false;
        for (int i = 0; i < branchNames.length; i++) {
            if (branchNames[i].equalsIgnoreCase(branchName)) {
                int income = calculateBranchIncome(i);
                String status = getStatus(income);
                System.out.println("Branch      : " + branchNames[i]);
                System.out.println("Total Income: Rp " + income);
                System.out.println("Status      : " + status);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Branch not found!");
        }
    }
    
    public static void main(String[] args) {
        
        displayBranchIncome();
        displayStockDetails();
        displaySpecificBranchIncome("RoyalGarden 3");
 
        int totalAllBranches = 0;
        for (int i = 0; i < stock.length; i++) {
            totalAllBranches += calculateBranchIncome(i);
        }
        
        System.out.println("Total Income All Branches: Rp " + totalAllBranches);
        
    }
}