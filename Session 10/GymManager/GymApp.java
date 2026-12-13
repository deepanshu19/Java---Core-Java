package GymManager;

import java.util.Iterator;

public class GymApp {

	public static void main(String[] args) {
		double baseFee = 1500;
		
		// 1 plain, 2 student, 2 premium, 1 VIP - all with base fee Rs. 1,500
		Member plain = new Member(1, "Aarav Shah", "Ahmedabad", baseFee);
		
		StudentMember s1 = new StudentMember(2, "Diya Patel", "Surat", baseFee, "LD College");
		StudentMember s2 = new StudentMember(3, "Kabir Mehta", "Vadodara", baseFee, "MS University");
		
		PremiumMember p1 = new PremiumMember(4, "Neha Joshi", "Rajkot", baseFee, 21, "Rahul");
		PremiumMember p2 = new PremiumMember(5, "Rohan Desai", "Ahmedabad", baseFee, 22, "Priya");
		
		VipMember vip = new VipMember(6, "Isha Trivedi", "Gandhinagar", baseFee, 1, "Vikram", true);
		
		Member[] all = { plain, s1, s2, p1, p2, vip };
		
		 System.out.println("===== Member Cards with Monthly Charge =====");
		 double total = 0;
		 for(Member m:all) {
			 m.showCard();
			 System.out.printf("  Monthly charge: Rs. %.2f%n", m.monthlyCharge());
			 total += m.monthlyCharge();
		 }
		 
		 System.out.println("============================================");
	     System.out.printf("Total monthly charges: Rs. %.2f%n", total);
	     
	     System.out.println();
	     System.out.println("===== Overload demo (" + vip.getName() + ", 3 months) =====");
	        System.out.printf("renewalAmount(3)           : Rs. %.2f%n", vip.renewalAmount(3));
	        System.out.printf("renewalAmount(3, \"GYM10\")   : Rs. %.2f%n", vip.renewalAmount(3, "GYM10"));
	        
	        System.out.println();
	        System.out.println("===== 3-month renewal for every member =====");
	        System.out.printf("%-14s %12s %12s %12s%n", "Name", "No coupon", "GYM10", "gym10");
	        for(Member m:all) {
	        	System.out.printf("%-14s %12.2f %12.2f %12.2f%n",m.getName(),m.renewalAmount(3), m.renewalAmount(3, "GYM10"),
	                    m.renewalAmount(3, "gym10"));
	        }
	        
	}

}
