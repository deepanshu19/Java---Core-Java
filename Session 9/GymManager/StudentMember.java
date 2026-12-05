package GymManager;

public class StudentMember extends Member {
	private String collegeName;
	
	// baseFee is reduced by 20% before being passed to the parent
	public StudentMember(int memberId, String name, String city, double baseFee, String collegeName) {
		super(memberId, collegeName, city, baseFee*0.80);
		this.collegeName = collegeName;
	}
	
	public void showCollege() {
		System.out.println("  College: " + collegeName);
	}
	

}
