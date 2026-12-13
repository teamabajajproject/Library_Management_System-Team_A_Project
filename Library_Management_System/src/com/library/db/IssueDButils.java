package com.library.db;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import com.library.poj.IssuedBook;

public class IssueDButils implements DBCredentials {

	static Connection conn;

	static {
		try {
			conn = DriverManager.getConnection(url, username, password);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/***
	 * @author Tushar
	 * @param studentId
	 * @param bookId
	 * @return issue book to student
	 * @throws SQLException
	 */
	public String issueBook(int studentId, int bookId) throws SQLException {
		if (getIssuedCount(studentId) >= 3) {
			return "Student already has 3 books issued.";
		}

		int qty = getBookQuantity(bookId);
		if (qty == -1) {
			return "Book ID not found.";
		}
		if (qty <= 0) {
			return "Book is out of stock.";
		}

		LocalDate issueDate = LocalDate.now();
		LocalDate dueDate = issueDate.plusDays(15);

		String insertSql = "insert into IssuDetails (student_id, book_id, issue_date, due_date, status) values (?, ?, ?, ?, 'ISSUED')";
		String updateSql = "update books set quantity = quantity - 1 where bookid = ?";
		try (PreparedStatement ps1 = conn.prepareStatement(insertSql);
				PreparedStatement ps2 = conn.prepareStatement(updateSql)) {

			ps1.setInt(1, studentId);
			ps1.setInt(2, bookId);
			ps1.setDate(3, Date.valueOf(issueDate));
			ps1.setDate(4, Date.valueOf(dueDate));
			ps1.executeUpdate();

			ps2.setInt(1, bookId);
			ps2.executeUpdate();
			return "Book issued! Issue Date: " + issueDate + ", Due Date: " + dueDate;
		} catch (SQLException e) {
			throw e;
		}
	}

	/***
	 * @author Tushar
	 * @param studentId
	 * @param bookId
	 * @return return book from student
	 * @throws SQLException
	 */
	public String returnBook(int studentId, int bookId) throws SQLException {
		String findSql = "select issue_id, due_date from IssuDetails where student_id = ? and book_id = ? and status = 'ISSUED' order by issue_id asc limit 1";

		int issueId = -1;
		LocalDate dueDate = null;

		try (PreparedStatement ps = conn.prepareStatement(findSql)) {
			ps.setInt(1, studentId);
			ps.setInt(2, bookId);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					issueId = rs.getInt("issue_id");
					dueDate = rs.getDate("due_date").toLocalDate();
				}
			}
		}

		if (issueId == -1) {
			return "No active issue record found for this student and book.";
		}

		LocalDate today = LocalDate.now();
		long lateDays = ChronoUnit.DAYS.between(dueDate, today);
		double fine = lateDays > 0 ? lateDays * 10 : 0;

		String updateIssue = "update IssuDetails set return_date = ?, fine = ?, status = 'RETURNED' where issue_id = ?";
		String updateBook = "update books set quantity = quantity + 1 where bookid = ?";

		try (PreparedStatement ps1 = conn.prepareStatement(updateIssue);
				PreparedStatement ps2 = conn.prepareStatement(updateBook)) {

			ps1.setDate(1, Date.valueOf(today));
			ps1.setDouble(2, fine);
			ps1.setInt(3, issueId);
			ps1.executeUpdate();

			ps2.setInt(1, bookId);
			ps2.executeUpdate();

			if (lateDays > 0) {
				return "Book returned! Late by " + lateDays + " days. Fine: ₹" + fine;
			}
			return "Book returned on time! Fine: ₹0";
		}
	}

	public List<IssuedBook> getAllIssuedBooks() {
		List<IssuedBook> list = new ArrayList<>();
		String sql = "select issue_id, student_id, book_id, issue_date, due_date, return_date, fine, status from IssuDetails order by issue_id desc";

		try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				Date ret = rs.getDate("return_date");
				LocalDate returnDate = ret != null ? ret.toLocalDate() : null;
				list.add(new IssuedBook(rs.getInt("issue_id"), rs.getInt("student_id"), rs.getInt("book_id"),
						rs.getDate("issue_date").toLocalDate(), rs.getDate("due_date").toLocalDate(), returnDate,
						rs.getDouble("fine"), rs.getString("status")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	/***
	 * @author Tushar
	 * @param studentId
	 * @return get issued book count for student
	 * @throws SQLException
	 */
	private int getIssuedCount(int studentId) throws SQLException {
		String sql = "select count(*) from IssuDetails where student_id = ? and status = 'ISSUED'";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, studentId);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? rs.getInt(1) : 0;
			}
		}
	}

	/***
	 * @author Tushar
	 * @param bookId
	 * @return get book quantity using bookid
	 * @throws SQLException
	 */
	private int getBookQuantity(int bookId) throws SQLException {
		String sql = "select quantity from books where bookid = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, bookId);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? rs.getInt("quantity") : -1;
			}
		}
	}
}
