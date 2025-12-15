package Library.main;

import Library.model.Book;
import Library.model.IssueRecord;
import Library.model.Member;
import Library.service.Library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        while(true){
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. View All Books");
            System.out.println("6. View Issue Records");

            System.out.println("7. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1:
                    System.out.println("Enter Book ID: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Enter Title: ");
                    String title = scanner.nextLine();

                    System.out.println("Enter author name: ");
                    String author = scanner.nextLine();


                    System.out.println("Enter price: ");
                    double price = scanner.nextDouble();


                    library.addBook((new Book(bookId,title,author,price)));
                    System.out.println("Book added succesfully");
                    break;


                case 2:
                    System.out.print("Enter Member ID: ");
                    int memberId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = scanner.nextLine();
            library.addMember(new Member(memberId,name,phone));
                    System.out.println("Member added succesfully");
                    break;

                case 3:
                    System.out.println("Enter Book ID to issue: ");
                    int issueBookID = scanner.nextInt();

                    System.out.println("Enter Member ID : ");
                    int issueMemberID = scanner.nextInt();


                    if(library.issueBook(issueBookID,issueMemberID)){
                        System.out.println("Book issued Succesfully.");
                    }else {
                        System.out.println("Issued failed (check availability or member status).");

                    }
                    break;

                case 4:
                    System.out.println("Enter Book ID to return : ");
                    int returnBookId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Enter Member ID : ");
                    int returnMemberID = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Member Type (STUDENT / FACULTY / VIP): ");
                    String memberType = scanner.nextLine();

                    if(library.returnBook(returnBookId, returnMemberID, memberType)){
                        System.out.println("Book returned successfully.");
                    } else {
                        System.out.println("Return failed.");
                    }
                    break;


                case 5:
                    System.out.println();
                    System.out.println("+--------+-----------------------+-------------------+--------+");
                    System.out.println("| ID     | Title                 | Author            | Issued |");
                    System.out.println("+--------+-----------------------+-------------------+--------+");

                    for (Book book : library.getAllBooks()) {

                        System.out.printf(
                                "| %-6d | %-21s | %-17s | %-6s |\n",
                                book.getBookId(),
                                book.getTitle(),
                                book.getAuthorName(),
                                book.issIssued() ? "YES" : "NO"
                        );
                    }

                    System.out.println("+--------+-----------------------+-------------------+--------+");
                    break;


                case 7:
                    System.out.println("Exiting system...");
                    scanner.close();
                    return;

                case 6:
                    System.out.println();
                    System.out.println("+--------+--------+----------+--------------+--------------+");
                    System.out.println("| Rec ID | BookID | MemberID | Issue Date   | Return Date  |");
                    System.out.println("+--------+--------+----------+--------------+--------------+");

                    for (IssueRecord r : library.getAllRecords()) {
                        System.out.printf(
                                "| %-6d | %-6d | %-8d | %-12s | %-12s |\n",
                                r.getRecordId(),
                                r.getBookId(),
                                r.getMemberId(),
                                r.getIssueDate(),
                                r.getReturnDate() == null ? "NOT RETURN" : r.getReturnDate()
                        );
                    }

                    System.out.println("+--------+--------+----------+--------------+--------------+");
                    break;



                default:
                    System.out.println("Invalid choice!");



            }
        }
    }
}
