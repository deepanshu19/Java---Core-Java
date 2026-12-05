package GymManager;

public class VipMember extends PremiumMember {
	private boolean hasSteamAccess;
	
	// VIP pays base fee + Rs. 1,200 in total:
    // we add Rs. 400 here, and PremiumMember adds its own Rs. 800.
	public VipMember(int memberId, String name, String city, double baseFee,
            int lockerNumber, String trainerName, boolean hasSteamAccess) {
		super(memberId, name, city, baseFee + 400, lockerNumber, trainerName);
        this.hasSteamAccess = hasSteamAccess;
	}
	
	public boolean hasSteamAccess() {
		return hasSteamAccess;
	}
}
