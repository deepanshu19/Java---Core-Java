package GymManager;

public class GymApp {

	public static void main(String[] args) {
		double baseFee = 1500;

        RegularMember regular = new RegularMember(1, "Aarav Shah", "Ahmedabad", baseFee);

        StudentMember s1 = new StudentMember(2, "Diya Patel", "Surat", baseFee, "LD College");
        StudentMember s2 = new StudentMember(3, "Kabir Mehta", "Vadodara", baseFee, "MS University");

        PremiumMember p1 = new PremiumMember(4, "Neha Joshi", "Rajkot", baseFee, 21, "Rahul");
        PremiumMember p2 = new PremiumMember(5, "Rohan Desai", "Ahmedabad", baseFee, 22, "Priya");

        VipMember vip = new VipMember(6, "Isha Trivedi", "Gandhinagar", baseFee, 1, "Vikram", true);
        
        Member[] all = {regular,s1,s2,p1,p2,vip};
        
        System.out.println("===== Setter validation test =====");
        RegularMember test = new RegularMember(99, "Test Member", "Pune", 1000);
        System.out.println("Start fee: " + test.getMonthlyFee());
        test.setMonthlyFee(450);
        System.out.println("After setMonthlyFee(450):  " + test.getMonthlyFee());
        test.setMonthlyFee(1800);
        System.out.println("After setMonthlyFee(1800): " + test.getMonthlyFee());
        
        System.out.println();
        System.out.println("===== Member cards =====");
        for(Member m:all) {
        	m.showCard();
        	System.out.printf("  Branch: %s | Monthly charge: Rs. %.2f%n",m.branchName(),m.monthlyCharge());
        }
        
        Billable[] bills = {
                regular, s1, s2, p1, p2, vip,
                new LockerRental(31), new LockerRental(32)
            };
        
        System.out.println();
        System.out.println("===== Bills =====");
        double grandTotal = 0;
        for(Billable b : bills) {
        	System.out.printf("%-32s Rs. %8.2f%n", b.billLabel(),b.monthlyCharge());
        	grandTotal += b.monthlyCharge();
        }
        
        System.out.println("---------------------------------------------");
        System.out.printf("%-32s Rs. %8.2f%n", "Grand total", grandTotal);

	}

}
