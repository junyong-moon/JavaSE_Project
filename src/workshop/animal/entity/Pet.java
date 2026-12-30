package workshop.animal.entity;

public interface Pet {
	String getName(); // 접근 제한자 생략시 public abstract 그대로 인식됨 (public, abstract, default, static만 허용)
	public abstract void setName(String name);
	void play();
}
