package GymManager;

public class VipMember extends PremiumMember {
		private boolean hasSteamAccess;
	    
	    public VipMember(int memberId, String name, String city, double baseFee,
	                     int lockerNumber, String trainerName, boolean hasSteamAccess) {
	        super(memberId, name, city, baseFee + 400, lockerNumber, trainerName);
	        this.hasSteamAccess = hasSteamAccess;
	    }

	    public boolean hasSteamAccess() {
	        return hasSteamAccess;
	    }

	   
	    @Override
	    public double monthlyCharge() {
	        return super.monthlyCharge() + 250;
	    }

	    @Override
	    public void showCard() {
	        super.showCard();
	        System.out.println("  [VIP] Code: " + membershipCode()
	                + " | Steam room access: " + (hasSteamAccess ? "Yes" : "No"));
	    }
}
