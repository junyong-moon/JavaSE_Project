package chapter5.oop.good;

/*
 * Employee emp = new Employee(); (X)
 * Employee mgr = new Manager(); (O)
 */
public abstract class Employee {

	private String name;
	protected double salary;

	public Employee() {
		super();
	}

	public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}

	public String getName() {
		return this.name;
	}

	// concrete method
	public double getSalary() {
		return this.salary;
	}

	// abstract method => 여기서는 메서드 선언만. 실제 구현은 자식 클래스한테 넘김 (오버라이딩 강제, 안되면 컴파일 안됨)
	public abstract void manageSalary(double rate);
}