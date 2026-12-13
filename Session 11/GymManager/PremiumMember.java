package GymManager;

public class PremiumMember  extends Member{
	 private int lockerNumber;
	    private String trainerName;

	    // Premium pays base fee + Rs. 800
	    public PremiumMember(int memberId, String name, String city, double baseFee,
	                         int lockerNumber, String trainerName) {
	        super(memberId, name, city, baseFee + 800);
	        this.lockerNumber = lockerNumber;
	        this.trainerName = trainerName;
	    }

	    public int getLockerNumber() {
	        return lockerNumber;
	    }

	    public String getTrainerName() {
	        return trainerName;
	    }

	    // Parent's monthlyCharge() is abstract, so start from the fee getter.
	    // Rs. 150 locker upkeep is added on top.
	    @Override
	    public double monthlyCharge() {
	        return getMonthlyFee() + 150;
	    }

	    @Override
	    public void showCard() {
	        super.showCard();
	        System.out.println("  [Premium] Code: " + membershipCode()
	                + " | Locker: " + lockerNumber + " | Trainer: " + trainerName);
	    }
}
