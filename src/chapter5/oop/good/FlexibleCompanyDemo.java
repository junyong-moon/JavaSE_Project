package chapter5.oop.good;

// 다형성 개념 예제
public class FlexibleCompanyDemo {
	public static void main(String[] args) {

		
//		MereClerk mereClerk1 = new MereClerk("철수", 100);
//		MereClerk mereClerk2 = new MereClerk("영희", 100);
//		Manager manager = new Manager("홍길동", 200);
		
		// Polymorphism 예제
		// 주의: manager는 Employee 타입에 근거하므로 getDepartment 메서드가 인식되지 않음
//		Employee mereClerk1 = new MereClerk("철수", 100);
//		Employee mereClerk2 = new MereClerk("영희", 100);
//		Employee manager = new Manager("홍길동", 200);
		
		Employee manager = new Manager("홍길동", 200, "인사");
		System.out.println(manager.getName() + " " + manager.getSalary()); // 이 시점에서는 getDepartment 사용 불가
		
		// Manager의 속성을 받아오기 위한 방법 (형변환) 1: 형변환 결과를 임시변수에 저장 후 메서드 호출
//		Manager m = (Manager) manager;
//		System.out.println(m.getDepartment());
		
		// Manager의 속성을 받아오기 위한 방법 (형변환) 2: 형변환하고 바로 메서드 호출
		System.out.println(((Manager) manager).getDepartment() + " " + manager.getName() + " " + manager.getSalary());
		
		Manager manager2 = new Manager("홍길동", 200, "기획");
		System.out.println(manager2.getDepartment() + " " + manager2.getName() + " " + manager2.getSalary());
		
		// Heterogeneous Collection (Polymorphism 활용)
		Employee[] emps = new Employee[3];
		emps[0] = new MereClerk("철수", 100);
		emps[1] = new MereClerk("영희", 100);
		emps[2] = new Manager("홍길동", 200, "개발");

		// Collection을 이용한 루프 구현
		System.out.println("현재 월급입니다.");
		for (Employee emp : emps) {
			if (emp instanceof Manager) { // TODO: Manager의 인스터스는 맞는데 왜 정작 속성은 Employee를 따르게 설계된건지 확인하기
				System.out.print(((Manager)emp).getDepartment() + "부서 관리자 ");
			}
			System.out.println(emp.getName() + "의 현재 월급은 " + emp.getSalary() + "만원 입니다.");
		}

//		System.out.println(mereClerk1.getName() + "의 현재 월급은 " + mereClerk1.getSalary() + " 만원 입니다.");
//		System.out.println(mereClerk2.getName() + "의 현재 월급은 " + mereClerk2.getSalary() + " 만원 입니다.");
//		System.out.println(manager.getName() + "의 현재 월급은 " + manager.getSalary() + " 만원 입니다.");

		System.out.println("");

		System.out.println("올린 후의 월급입니다.");
		for (Employee emp : emps) {
			emp.manageSalary(10);
			if (emp instanceof Manager) {
				System.out.print(((Manager)emp).getDepartment() + "부서 관리자 ");
			}
			System.out.println(emp.getName() + "의 새 월급은 " + emp.getSalary() + "만원 입니다.");
		}

//		mereClerk1.manageSalary(10);
//		System.out.println(mereClerk1.getName() + "의 현재 월급은 " + mereClerk1.getSalary() + " 만원 입니다.");
//
//		mereClerk2.manageSalary(10);
//		System.out.println(mereClerk2.getName() + "의 현재 월급은 " + mereClerk2.getSalary() + " 만원 입니다.");
//
//		manager.manageSalary(10);
//		System.out.println(manager.getName() + "의 현재 월급은 " + manager.getSalary() + " 만원 입니다.");

	}
}
