package com.library.poj;

public class Students {

	private int student_id;
	private String name;
	private String roll_number;
	private String course;
	private String mobile_number;

	public Students(){}

	public Students(int student_id, String name, String roll_number, String course, String mobile_number) {
		super();
		this.student_id = student_id;
		this.name = name;
		this.roll_number = roll_number;
		this.course = course;
		this.mobile_number = mobile_number;
	}

	public int getStudent_id() {
		return student_id;
	}

	public void setStudent_id(int student_id) {
		this.student_id = student_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRoll_number() {
		return roll_number;
	}

	public void setRoll_number(String roll_number) {
		this.roll_number = roll_number;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getMobile_number() {
		return mobile_number;
	}

	public void setMobile_number(String mobile_number) {
		this.mobile_number = mobile_number;
	}

	@Override
	public String toString() {
		return "Students [student_id=" + student_id + ", name=" + name + ", roll_number=" + roll_number + ", course="
				+ course + ", mobile_number=" + mobile_number + "]";
	}

}
