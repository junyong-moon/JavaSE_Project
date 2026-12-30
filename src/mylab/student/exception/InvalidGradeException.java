package mylab.student.exception;

// 학년 설정값이 허용된 범위 밖일 때 발생하는 예외 클래스
public class InvalidGradeException extends Exception {
	public InvalidGradeException(String errorMessage) {
		super(errorMessage);
	}
}
