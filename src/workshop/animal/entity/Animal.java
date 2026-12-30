package workshop.animal.entity;

public abstract class Animal {
	protected int legs;
	
	protected Animal(int legs) {
		this.legs = legs;
	}
	
	//Abstract Method
	public abstract void eat();
	
	//Concrete Method
	public void walk() {
		System.out.println("이 동물은 " + legs + "발로 걷는다!!");
	}
}
