package com.library.cls;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.library.colors.Colors;
import com.library.db.BookDButils;
import com.library.db.IssueDButils;
import com.library.db.StudentDButils;
import com.library.poj.Book;
import com.library.poj.IssuedBook;
import com.library.poj.Students;

public class LibraryManagement {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		BookDButils bookDb = new BookDButils();
		StudentDButils studentDb = new StudentDButils();
		IssueDButils issueDb = new IssueDButils();

		System.out.println(Colors.CYAN + Colors.BOLD);
		System.out.println("\n==========================================================");
		System.out.println("             LIBRARY MANAGEMENT SYSTEM                 ");
		System.out.println("==========================================================");
		System.out.println(Colors.RESET);

		String choice;

		do {
			System.out.println(Colors.YELLOW + "\n========== MAIN MENU ==========" + Colors.RESET);
			System.out.println(Colors.GREEN + "1. Book Management");
			System.out.println("2. Borrower Portal");
			System.out.println(Colors.PURPLE + "3. Issue & Return Management");
			System.out.println(Colors.RED + "4. Exit" + Colors.RESET);

			System.out.print("\nEnter your choice: ");
			choice = sc.nextLine().trim();

			switch (choice) {
			case "1":
				bookMenu(sc, bookDb);
				break;
			case "2":
				studentMenu(sc, studentDb);
				break;
			case "3":
				issueMenu(sc, issueDb);
				break;
			case "4":
				System.out.println(Colors.CYAN + "Thank You! Exiting Application..." + Colors.RESET);
				break;
			default:
				System.out.println(Colors.RED + "Invalid Choice! Please Try Again." + Colors.RESET);
			}

		} while (!choice.equals("4"));

		sc.close();
	}

	/***
	 * @author Pranav
	 * @param sc
	 * @param db
	 * @return Display Book Management Menu
	 */
	private static void bookMenu(Scanner sc, BookDButils db) {
		String choice;
		do {
			System.out.println(Colors.YELLOW + "\n========== BOOK MANAGEMENT ==========" + Colors.RESET);
			System.out.println(Colors.GREEN + "1. Add Book");
			System.out.println("2. View All Books");
			System.out.println("3. Update Book");
			System.out.println("4. Delete Book");
			System.out.println(Colors.PURPLE + "5. Search Book");
			System.out.println(Colors.RED + "6. Back to Main Menu" + Colors.RESET);

			System.out.print("Enter your choice: ");
			choice = sc.nextLine().trim();

			switch (choice) {
			case "1":
				try {
					System.out.print("Enter Book Name: ");
					String bookName = sc.nextLine();

					System.out.print("Enter Author: ");
					String author = sc.nextLine();

					System.out.print("Enter Category: ");
					String category = sc.nextLine();

					System.out.print("Enter Price: ");
					Double price = Double.parseDouble(sc.nextLine().trim());

					System.out.print("Enter Quantity: ");
					int quantity = Integer.parseInt(sc.nextLine().trim());

					Book book = new Book(0, bookName, author, category, price, quantity);
					if (db.addBook(book)) {
						System.out.println(Colors.GREEN + "Book Added Successfully!" + Colors.RESET);
					} else {
						System.out.println(Colors.RED + "Book Not Added!" + Colors.RESET);
					}
				} catch (NumberFormatException e) {
					System.out.println(Colors.RED + "Invalid Price or Quantity!" + Colors.RESET);
				} catch (SQLException e) {
					e.printStackTrace();
				}
				break;

			case "2":
				List<Book> books = db.getAllBooks();
				if (books.isEmpty()) {
					System.out.println("No Books Found!");
				} else {
					System.out.println(Colors.CYAN + "\n========== BOOK DETAILS ==========" + Colors.RESET);
					for (Book b : books) {
						System.out.println(b);
					}
				}
				break;

			case "3":
				try {
					System.out.print("Enter Book ID: ");
					int id = Integer.parseInt(sc.nextLine().trim());

					System.out.print("Enter New Book Name: ");
					String bookName = sc.nextLine();

					System.out.print("Enter New Author: ");
					String author = sc.nextLine();

					System.out.print("Enter New Category: ");
					String category = sc.nextLine();

					System.out.print("Enter New Price: ");
					Double price = Double.parseDouble(sc.nextLine().trim());

					System.out.print("Enter New Quantity: ");
					int quantity = Integer.parseInt(sc.nextLine().trim());

					Book book = new Book(id, bookName, author, category, price, quantity);
					int result = db.updateBook(book);
					if (result > 0) {
						System.out.println(Colors.GREEN + "Book Updated Successfully!" + Colors.RESET);
					} else {
						System.out.println(Colors.RED + "Book ID Not Found!" + Colors.RESET);
					}
				} catch (NumberFormatException e) {
					System.out.println(Colors.RED + "Invalid Input!" + Colors.RESET);
				} catch (SQLException e) {
					e.printStackTrace();
				}
				break;

			case "4":
				try {
					System.out.print("Enter Book ID to Delete: ");
					int id = Integer.parseInt(sc.nextLine().trim());
					int result = db.deleteBook(id);
					if (result > 0) {
						System.out.println(Colors.GREEN + "Book Deleted Successfully!" + Colors.RESET);
					} else {
						System.out.println(Colors.RED + "Book ID Not Found!" + Colors.RESET);
					}
				} catch (NumberFormatException e) {
					System.out.println(Colors.RED + "Invalid Book ID!" + Colors.RESET);
				} catch (SQLException e) {
					e.printStackTrace();
				}
				break;

			case "5":
				System.out.print("Enter keyword (Book Name, Author, or Category): ");
				String keyword = sc.nextLine().trim();
				List<Book> searchResults = db.searchBook(keyword);
				if (searchResults.isEmpty()) {
					System.out.println("No matching books found!");
				} else {
					System.out.println(Colors.CYAN + "\n========== SEARCH RESULTS ==========" + Colors.RESET);
					for (Book b : searchResults) {
						System.out.println(b);
					}
				}
				break;

			case "6":
				break;

			default:
				System.out.println(Colors.RED + "Invalid Choice! Please Try Again." + Colors.RESET);
			}
		} while (!choice.equals("6"));
	}

	/***
	 * @author Pranav
	 * @param sc
	 * @param db
	 * @return Display Borrower Portal Menu
	 */
	private static void studentMenu(Scanner sc, StudentDButils db) {
		String choice;
		do {
			System.out.println(Colors.YELLOW + "\n========== BORROWER PORTAL ==========" + Colors.RESET);
			System.out.println(Colors.GREEN + "1. Get All Borrowers");
			System.out.println("2. Insert Borrower");
			System.out.println("3. Delete Borrower");
			System.out.println("4. Update Borrower");
			System.out.println(Colors.PURPLE + "5. Get Borrowers By Name");
			System.out.println("6. Get Borrowers By ID");
			System.out.println("7. Get Borrowers By Roll Number");
			System.out.println(Colors.RED + "8. Back to Main Menu" + Colors.RESET);

			System.out.print("Enter your choice: ");
			choice = sc.nextLine().trim();

			switch (choice) {
			case "1":
				List<Students> students = db.getAllStudents();
				if (students.isEmpty()) {
					System.out.println("No Borrowers Found!");
				} else {
					for (Students s : students) {
						System.out.println(s);
					}
				}
				break;

			case "2":
				System.out.print("Enter name: ");
				String name = sc.nextLine();

				System.out.print("Enter roll number: ");
				String rollNumber = sc.nextLine();

				System.out.print("Enter course: ");
				String course = sc.nextLine();

				System.out.print("Enter mobile number: ");
				String mobileNumber = sc.nextLine();

				Students std = new Students(0, name, rollNumber, course, mobileNumber);
				System.out.println(db.insertStudent(std));
				break;

			case "3":
				try {
					System.out.print("Enter id: ");
					int id = Integer.parseInt(sc.nextLine().trim());
					System.out.println(db.deleteStudent(id));
				} catch (NumberFormatException e) {
					System.out.println(Colors.RED + "Invalid Borrower ID!" + Colors.RESET);
				}
				break;

			case "4":
				try {
					System.out.print("Enter id: ");
					int idUpdate = Integer.parseInt(sc.nextLine().trim());

					System.out.print("Enter name: ");
					String nameUpdate = sc.nextLine();

					System.out.print("Enter roll number: ");
					String rollUpdate = sc.nextLine();

					System.out.print("Enter course: ");
					String courseUpdate = sc.nextLine();

					System.out.print("Enter mobile number: ");
					String mobileUpdate = sc.nextLine();

					Students stdUpdate = new Students(idUpdate, nameUpdate, rollUpdate, courseUpdate, mobileUpdate);
					System.out.println(db.updateStudent(stdUpdate));
				} catch (NumberFormatException e) {
					System.out.println(Colors.RED + "Invalid Borrower ID!" + Colors.RESET);
				}
				break;

			case "5":
				System.out.print("Enter name: ");
				String searchName = sc.nextLine();
				System.out.println(db.getStudentsByName(searchName));
				break;

			case "6":
				try {
					System.out.print("Enter id: ");
					int searchId = Integer.parseInt(sc.nextLine().trim());
					System.out.println(db.getStudentsById(searchId));
				} catch (NumberFormatException e) {
					System.out.println(Colors.RED + "Invalid Student ID!" + Colors.RESET);
				}
				break;

			case "7":
				System.out.print("Enter roll number: ");
				String searchRoll = sc.nextLine();
				System.out.println(db.getStudentsByRollNumber(searchRoll));
				break;

			case "8":
				break;

			default:
				System.out.println(Colors.RED + "Invalid Choice! Please Try Again." + Colors.RESET);
			}
		} while (!choice.equals("8"));
	}

	/***
	 * @author Pranav
	 * @param sc
	 * @param issueDb
	 * @return Display Book Issue and Return Menu
	 */
	private static void issueMenu(Scanner sc, IssueDButils issueDb) {
		String choice;
		do {
			System.out.println(Colors.YELLOW + "\n========== ISSUE & RETURN ==========" + Colors.RESET);
			System.out.println(Colors.GREEN + "1. Issue Book");
			System.out.println("2. Return Book");
			System.out.println(Colors.PURPLE + "3. View Issued Book Details");
			System.out.println(Colors.RED + "4. Back to Main Menu" + Colors.RESET);

			System.out.print("Enter your choice: ");
			choice = sc.nextLine().trim();

			switch (choice) {
			case "1":
				try {
					System.out.print("Enter Borrower ID: ");
					int studentId = Integer.parseInt(sc.nextLine().trim());

					System.out.print("Enter Book ID: ");
					int bookId = Integer.parseInt(sc.nextLine().trim());

					System.out.println(issueDb.issueBook(studentId, bookId));
				} catch (NumberFormatException e) {
					System.out.println(Colors.RED + "Invalid Borrower ID or Book ID!" + Colors.RESET);
				} catch (SQLException e) {
					e.printStackTrace();
				}
				break;

			case "2":
				try {
					System.out.print("Enter Borrower ID: ");
					int studentId = Integer.parseInt(sc.nextLine().trim());

					System.out.print("Enter Book ID: ");
					int bookId = Integer.parseInt(sc.nextLine().trim());

					System.out.println(issueDb.returnBook(studentId, bookId));
				} catch (NumberFormatException e) {
					System.out.println(Colors.RED + "Invalid Student ID or Book ID!" + Colors.RESET);
				} catch (SQLException e) {
					e.printStackTrace();
				}
				break;

			case "3":
				List<IssuedBook> issuedBooks = issueDb.getAllIssuedBooks();
				if (issuedBooks.isEmpty()) {
					System.out.println("No Issued Book Records Found!");
				} else {
					System.out.println(Colors.CYAN + "\n========== ISSUED BOOK DETAILS ==========" + Colors.RESET);
					for (IssuedBook ib : issuedBooks) {
						System.out.println(ib);
					}
				}
				break;

			case "4":
				break;

			default:
				System.out.println(Colors.RED + "Invalid Choice! Please Try Again." + Colors.RESET);
			}
		} while (!choice.equals("4"));
	}
}
