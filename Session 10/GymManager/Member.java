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
   	
   	public double monthlyCharge() {
   		return monthlyFee;
   	}
   	
   	public double renewalAmount(int months) {
   		return months * monthlyCharge();
   	}
   	
   	public double renewalAmount(int months,String couponCode) {
   		double amount = renewalAmount(months);
   		if("GYM10".equals(couponCode)) {
   			amount = amount * 0.90;
   		}
   		
   		return amount;
   	}
   	
   	public void showCard() {
   		System.out.printf("Member #%d | %s | %s | Monthly fee: Rs. %.2f%n",
                memberId, name, city, monthlyFee);
   	}
}
