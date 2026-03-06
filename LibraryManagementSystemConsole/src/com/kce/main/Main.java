package com.kce.main;

import java.util.Scanner;

import com.kce.service.LibraryService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryService service = new LibraryService();

        int choice;

        do {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Member Report");
            System.out.println("7. Book Report");
            System.out.println("8. Top Borrowers");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Book ID: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Copies: ");
                    int copies = sc.nextInt();

                    service.addBook(bookId, title, author, copies);
                    break;

                case 2:
                    System.out.print("Member ID: ");
                    int memberId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Member Name: ");
                    String name = sc.nextLine();

                    service.registerMember(memberId, name);
                    break;

                case 3:
                    System.out.print("Member ID: ");
                    int borrowMemberId = sc.nextInt();

                    System.out.print("Book ID: ");
                    int borrowBookId = sc.nextInt();

                    service.borrowBook(borrowMemberId, borrowBookId);
                    break;

                case 4:
                    System.out.print("Member ID: ");
                    int returnMemberId = sc.nextInt();

                    System.out.print("Book ID: ");
                    int returnBookId = sc.nextInt();

                    service.returnBook(returnMemberId, returnBookId);
                    break;

                case 5:
                    System.out.print("Enter title or author keyword: ");
                    String keyword = sc.nextLine();

                    service.searchBook(keyword);
                    break;

                case 6:
                    System.out.print("Enter Member ID: ");
                    int reportMemberId = sc.nextInt();

                    service.memberReport(reportMemberId);
                    break;

                case 7:
                    System.out.print("Enter Book ID: ");
                    int reportBookId = sc.nextInt();

                    service.bookReport(reportBookId);
                    break;

                case 8:
                    service.topBorrowers();
                    break;

                case 9:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}
