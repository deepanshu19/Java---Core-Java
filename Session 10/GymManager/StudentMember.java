package GymManager;

public class StudentMember extends Member {
	private String collegeName;

	public StudentMember(int memberId, String name, String city, double baseFee, String collegeName) {
		super(memberId, name, city, baseFee * 0.80);
		this.collegeName = collegeName;
	}
	
	public void showCollege() {
		 System.out.println("  College: " + collegeName);
	}
	
	 @Override
	public void showCard() {
		super.showCard();
		 System.out.println("  [Student] College: " + collegeName + " (20% student discount)");
	}
}
