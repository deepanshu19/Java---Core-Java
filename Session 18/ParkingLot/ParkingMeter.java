package ParkingLot;

public class ParkingMeter implements Runnable {
	private final String bayName;
	private final int ratePerTick;
	private final long delayMillis;
	private int fee = 0;
	
	public ParkingMeter(String bayName, int ratePerTick, long delayMillis) {
		this.bayName = bayName;
		this.ratePerTick = ratePerTick;
		this.delayMillis = delayMillis;
	}
	
	@Override
	public void run() {
		for(int i=0;i<5;i++) {
			try {
				Thread.sleep(delayMillis);
			}catch (InterruptedException e) {
				System.out.println(bayName+" interrupted");
				Thread.currentThread().interrupt();
				return;
			}
			fee+=ratePerTick;
			System.out.println(bayName + " fee: ₹" + fee);
		}
	}
	
	public String getBayName() {
		return bayName;
	}
	
	public int getFee() {
		return fee;
	}
	
}
