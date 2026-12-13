package com.library.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.library.poj.Students;

public class StudentDButils implements DBCredentials {

	static Connection conn;

	static {
		try {
			conn = DriverManager.getConnection(url, username, password);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/***
	 * @author Ujjwal
	 * @return get all students list
	 */
	public List<Students> getAllStudents() {
		List<Students> stdList = new ArrayList<>();

		try (PreparedStatement ps = conn.prepareStatement("select * from students"); ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				stdList.add(
						new Students(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5)));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return stdList;
	}

	/***
	 * @author Ujjwal
	 * @param std
	 * @return insert student into db
	 */
	public String insertStudent(Students std) {
		String sql = "insert into students(name, roll_number, course, mobile_number) values(?, ?, ?, ?)";
		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, std.getName());
			pstmt.setString(2, std.getRoll_number());
			pstmt.setString(3, std.getCourse());
			pstmt.setString(4, std.getMobile_number());
			pstmt.executeUpdate();
			return "Data Inserted Successfully!";
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "Something went wrong!";
	}

	public String deleteStudent(int id) {
		try (PreparedStatement pstmt = conn.prepareStatement("delete from students where student_id = ?")) {
			pstmt.setInt(1, id);
			int rows = pstmt.executeUpdate();
			if (rows > 0) {
				return "Data Deleted Successfully!";
			}
			return "Student ID Not Found!";
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "Something went wrong!";
	}

	/***
	 * @author Ujjwal
	 * @param std
	 * @return update student into database
	 */
	public String updateStudent(Students std) {
		String sql = "update students set name = ?, roll_number = ?, course = ?, mobile_number = ? where student_id = ?";
		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, std.getName());
			pstmt.setString(2, std.getRoll_number());
			pstmt.setString(3, std.getCourse());
			pstmt.setString(4, std.getMobile_number());
			pstmt.setInt(5, std.getStudent_id());
			int rows = pstmt.executeUpdate();
			if (rows > 0) {
				return "Data Updated Successfully!";
			}
			return "Student ID Not Found!";
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "Something went wrong!";
	}

	/***
	 * @author Ujjwal
	 * @param name
	 * @return get students list by there name
	 */
	public List<Students> getStudentsByName(String name) {
		List<Students> stdList = new ArrayList<>();
		try (PreparedStatement ps = conn.prepareStatement("select * from students where name = ?")) {
			ps.setString(1, name);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					stdList.add(new Students(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4),
							rs.getString(5)));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return stdList;
	}

	/***
	 * @author Ujjwal
	 * @param id
	 * @return get students by id
	 */
	public List<Students> getStudentsById(int id) {
		List<Students> stdList = new ArrayList<>();
		try (PreparedStatement ps = conn.prepareStatement("select * from students where student_id = ?")) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					stdList.add(new Students(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4),
							rs.getString(5)));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return stdList;
	}

	/***
	 * @author Ujjwal
	 * @param rollNumber
	 * @return get student by there roll number
	 */
	public List<Students> getStudentsByRollNumber(String rollNumber) {
		List<Students> stdList = new ArrayList<>();
		try (PreparedStatement ps = conn.prepareStatement("select * from students where roll_number = ?")) {
			ps.setString(1, rollNumber);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					stdList.add(new Students(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4),
							rs.getString(5)));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return stdList;
	}

}
