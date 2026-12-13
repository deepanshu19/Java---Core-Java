package GymManager;

public abstract class Member implements Billable {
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
    
	public int getMemberId() {
		return memberId;
	}

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public double getMonthlyFee() {
		return monthlyFee;
	}
	public void setMonthlyFee(double monthlyFee) {
		if(monthlyFee<500 || monthlyFee>5000) {
			System.out.println("Invalid fee");
			return;
		}
		this.monthlyFee = monthlyFee;
	}
	
	protected String membershipCode() {
		return "GYM-"+memberId;
	}
	
	String branchName() {
		return "Satellite Branch";
	}
	
	@Override
	public abstract double monthlyCharge();
	
	@Override
	public String billLabel() {
		 return "Membership - " + name;
	}
	
	 public double renewalAmount(int months) {
	        return months * monthlyCharge();
	    }

	    // Overload 2: 10% off only when the code is exactly "GYM10"
	    public double renewalAmount(int months, String couponCode) {
	        double amount = renewalAmount(months);
	        if ("GYM10".equals(couponCode)) {
	            amount = amount * 0.90;
	        }
	        return amount;
	    }

	    public void showCard() {
	        System.out.printf("Member #%d | %s | %s | Monthly fee: Rs. %.2f%n",
	                memberId, name, city, monthlyFee);
	    }
}
