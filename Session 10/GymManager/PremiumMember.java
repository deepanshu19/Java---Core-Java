package GymManager;

public class PremiumMember extends Member{
	 private int lockerNumber;
	 private String trainerName;
	 
	 public PremiumMember(int memberId, String name, String city, double baseFee,int lockerNumber, String trainerName) {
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

	 @Override
	 public double monthlyCharge() {
		 return super.monthlyCharge() +150;
	 }
	 
	 @Override
	 public void showCard() {
		 super.showCard();
		 System.out.println("  [Premium] Locker: " + lockerNumber + " | Trainer: " + trainerName);
	 }
	 
}
