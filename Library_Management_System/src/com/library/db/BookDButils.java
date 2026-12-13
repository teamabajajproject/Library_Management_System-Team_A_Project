package com.library.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.library.poj.Book;

public class BookDButils implements DBCredentials {

	static Connection conn;

	static {
		try {

			conn = DriverManager.getConnection(url, username, password);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/***
	 * @author Sonu
	 * @return get all books
	 */
	public List<Book> getAllBooks() {

		List<Book> books = new ArrayList<>();

		try (PreparedStatement statement = conn.prepareStatement("select * from books");

				ResultSet result = statement.executeQuery()) {

			while (result.next()) {

				Book book = new Book(result.getInt(1), result.getString(2), result.getString(3), result.getString(4),
						result.getDouble(5), result.getInt(6));

				books.add(book);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return books;
	}

	/***
	 * @author Sonu
	 * @param book
	 * @return Add Books into Database
	 * @throws SQLException
	 */
	public boolean addBook(Book book) throws SQLException {

		String sql = "insert into books " + "(bookname, author, category, price, quantity) " + "values (?, ?, ?, ?, ?)";

		try (PreparedStatement statement = conn.prepareStatement(sql)) {

			statement.setString(1, book.getBookName());
			statement.setString(2, book.getAuthor());
			statement.setString(3, book.getCategory());
			statement.setDouble(4, book.getPrice());
			statement.setInt(5, book.getQuantity());

			int result = statement.executeUpdate();

			return result > 0;
		}
	}

	/***
	 * @author Sonu
	 * @param book
	 * @return update book into database
	 * @throws SQLException
	 */
	public int updateBook(Book book) throws SQLException {

		String sql = "update books set bookname=?, author=?, " + "category=?, price=?, quantity=? WHERE bookid=?";

		try (PreparedStatement statement = conn.prepareStatement(sql)) {

			statement.setString(1, book.getBookName());
			statement.setString(2, book.getAuthor());
			statement.setString(3, book.getCategory());
			statement.setDouble(4, book.getPrice());
			statement.setInt(5, book.getQuantity());
			statement.setInt(6, book.getBookId());

			return statement.executeUpdate();
		}
	}

	/***
	 * @author Sonu
	 * @param bookId
	 * @return delete book from database
	 * @throws SQLException
	 */
	public int deleteBook(int bookId) throws SQLException {

		String sql = "delete from books where bookid=?";

		try (PreparedStatement statement = conn.prepareStatement(sql)) {

			statement.setInt(1, bookId);

			return statement.executeUpdate();
		}
	}

	/***
	 * @author Sonu
	 * @param keyword
	 * @return search book with given name
	 */
	public List<Book> searchBook(String keyword) {

		List<Book> books = new ArrayList<>();

		String sql = "SELECT * FROM books WHERE bookname LIKE ? " + "OR author LIKE ? " + "OR category LIKE ?";

		try (PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, "%" + keyword + "%");
			ps.setString(2, "%" + keyword + "%");
			ps.setString(3, "%" + keyword + "%");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				Book book = new Book(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getDouble(5),
						rs.getInt(6));

				books.add(book);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return books;
	}

}
