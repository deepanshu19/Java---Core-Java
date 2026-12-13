package GymManager;

public class LockerRental implements Billable{
	private int lockerNumber;
	
	public LockerRental(int lockerNumber) {
		this.lockerNumber = lockerNumber;
	}
	
	@Override
	public double monthlyCharge() {
		return 300;
	}
	
	@Override
	public String billLabel() {
		return "Locker rental - locker " + lockerNumber;
	}

}
