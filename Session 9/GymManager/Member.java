package GymManager;

public class Member {
	private int memberId;
	private String name;
	private String city;
	private double monthlyFee;
	
	public Member(int memberId, String name, String city, double monthlyFee) {
		this.memberId = memberId;
		this.name = name;
		this.city = city;
		this.monthlyFee = monthlyFee;
	}
	
	public String getName() {
		return name;
	}
	
	public double getMonthlyFee() {
		return monthlyFee;
	}
	
	public void showCard() {
		 System.out.printf("Member #%d | %s | %s | Monthly fee: Rs. %.2f%n",
	                memberId, name, city, monthlyFee);
	}
}
