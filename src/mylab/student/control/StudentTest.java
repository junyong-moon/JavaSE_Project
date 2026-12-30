package mylab.student.control;

import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

public class StudentTest {
	public static void main(String[] args) {
		
		// 기본 생성자 활용
		Student student1 = new Student();
		try {
			
//		Student student1 = new Student("N10000001", "김민수", "컴퓨터공학", 3);
		
		// 필드별 값 적용
		student1.setStudentId("N10000001");
		student1.setName("김민수");
		student1.setMajor("컴퓨터공학");
		student1.setGrade(3);
		
		// 허용된 범위 밖으로 학년 설정
		student1.setGrade(5);
		
		} catch (InvalidGradeException e) {
			System.err.println(e.getMessage());
			
		} finally {
			// 마지막으로 등록된 정상값 출력
			System.out.println(student1);
		}
	}
}
