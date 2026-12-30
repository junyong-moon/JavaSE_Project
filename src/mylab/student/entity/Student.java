package mylab.student.entity;

import mylab.student.exception.InvalidGradeException;

public class Student {
	private String studentId;
	private String name;
	private String major;
	private int grade;

	// 기본 생성자 선언 및 정의
	public Student() {
	}

	// 생성자 중복정의
	public Student(String studentId, String name, String major, int grade) throws InvalidGradeException {
		// 허용된 범위 외의 값이 들어왔을 때 InvalidGradeException 발생
		if (grade < 1 || grade > 4) {
			throw new InvalidGradeException("학년은 1~4 사이의 값이어야 합니다.");
		}

		this.studentId = studentId;
		this.name = name;
		this.major = major;
		this.grade = grade;
	}

	// 디버깅: 오류 발생 후 기존 등록값이 적용되는지 확인
	@Override
	public String toString() {
		return "학번: " + this.studentId + "\t이름: " + this.name 
				+ "\t전공: " + this.major + "\t학년: " + this.grade;
	}

	public String getStudentId() {
		return studentId;
	}

	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMajor() {
		return major;
	}

	public void setMajor(String major) {
		this.major = major;
	}

	public int getGrade() {
		return grade;
	}

	// 허용된 범위 외의 값이 들어왔을 때 InvalidGradeException 발생
	public void setGrade(int grade) throws InvalidGradeException {
		if (grade < 1 || grade > 4) {
			throw new InvalidGradeException("학년은 1~4 사이의 값이어야 합니다.");
		}

		this.grade = grade;
	}

}
