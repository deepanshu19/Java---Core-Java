package GymManager;

public class GymApp {

	public static void main(String[] args) {
		double baseFee = 1500;
		
		 // 1 plain, 2 student, 2 premium, 1 VIP - all with base fee Rs. 1,500
		Member plain  = new Member(1, "Aarav Shah", "Ahmedabad", baseFee);
		
		StudentMember s1 = new StudentMember(2, "Diya Patel", "Surat", baseFee, "LD College");
		StudentMember s2 = new StudentMember(3, "Kabir Mehta", "Vadodara", baseFee, "MS University");

        PremiumMember p1 = new PremiumMember(4, "Neha Joshi", "Rajkot", baseFee, 21, "Rahul");
        PremiumMember p2 = new PremiumMember(5, "Rohan Desai", "Ahmedabad", baseFee, 22, "Priya");

        VipMember vip = new VipMember(6, "Isha Trivedi", "Gandhinagar", baseFee, 1, "Vikram", true);
        
     // A parent-type array can hold child objects
        Member[] all = { plain, s1, s2, p1, p2, vip };
        
        System.out.println("===== Member Cards =====");
        for(Member m:all) {
        	m.showCard();
        }
        
        double total = 0;
        Member topPayer = all[0];
        for(Member m:all) {
        	total += m.getMonthlyFee();
        	if(m.getMonthlyFee() > topPayer.getMonthlyFee()) {
        		topPayer = m;
        	}
        }
        
        System.out.println("========================");
        System.out.printf("Total monthly fees: Rs. %.2f%n", total);
        System.out.println("Member paying the most: " + topPayer.getName());

	}

}
