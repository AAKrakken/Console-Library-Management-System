package LibraryManagementSystem;

import java.util.Scanner;

public class Console {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while(true) {
            System.out.println("Welcome to Weston Library Management System.");
            System.out.println("1. Add Book\n" +
                    "2. Search Book\n" +
                    "3. Issue Book\n" +
                    "4. Return Book\n" +
                    "5. Add Member\n" +
                    "6. Show Issued Books\n" +
                    "7. Save\n" +
                    "8. Exit");
            System.out.println("Please enter a number");

            int inp = scan.nextInt();
            switch(inp) {
                case 1:
                    System.out.println("Adding a new book...");
                    break;
                case 2:
                    System.out.println("Searching for book...");
                    break;
                case 3:
                    System.out.println("Issuing book...");
                    break;
                case 4:
                    System.out.println("Returning book...");
                    break;
                case 5:
                    System.out.println("Adding a member...");
                    break;
                case 6:
                    System.out.println("Listing Issued books...");
                    break;
                case 7:
                    System.out.println("Saving state...");
                    break;
                case 8:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Wrong input, please try again.");
                break;
            }
        }
    }
}
