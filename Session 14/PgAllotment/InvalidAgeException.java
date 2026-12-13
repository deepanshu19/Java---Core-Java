package PgAllotment;

public class InvalidAgeException extends Exception {
	private final int age;
	
	public InvalidAgeException(int age) {
		super("Invalid age: " + age);
		this.age = age;
	}
	
	public int getAge() {
		return age;
	}
}
