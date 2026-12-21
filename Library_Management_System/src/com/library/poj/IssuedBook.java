package com.library.poj;

import java.time.LocalDate;

public class IssuedBook {

	private int issueId;
	private int studentId;
	private int bookId;
	private LocalDate issueDate;
	private LocalDate dueDate;
	private LocalDate returnDate;
	private double fine;
	private String status;

	public IssuedBook(){}

	public IssuedBook(int issueId, int studentId, int bookId, LocalDate issueDate, LocalDate dueDate,
			LocalDate returnDate, double fine, String status) {
		this.issueId = issueId;
		this.studentId = studentId;
		this.bookId = bookId;
		this.issueDate = issueDate;
		this.dueDate = dueDate;
		this.returnDate = returnDate;
		this.fine = fine;
		this.status = status;
	}

	public int getIssueId() {
		return issueId;
	}

	public void setIssueId(int issueId) {
		this.issueId = issueId;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public LocalDate getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(LocalDate issueDate) {
		this.issueDate = issueDate;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	public LocalDate getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(LocalDate returnDate) {
		this.returnDate = returnDate;
	}

	public double getFine() {
		return fine;
	}

	public void setFine(double fine) {
		this.fine = fine;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "IssuedBook [issueId=" + issueId + ", studentId=" + studentId + ", bookId=" + bookId + ", issueDate="
				+ issueDate + ", dueDate=" + dueDate + ", returnDate=" + returnDate + ", fine=₹" + fine + ", status="
				+ status + "]";
	}
}
