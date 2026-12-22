package ParkingLot;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class ParkingApp {

	public static void main(String[] args) throws InterruptedException {
		List<ParkingMeter> meters = new ArrayList<>();
		List<Thread> threads = new ArrayList<>();
		
		meters.add(new ParkingMeter("Bay-1", 10, 1000));
		meters.add(new ParkingMeter("Bay-2", 15, 1500));
		meters.add(new ParkingMeter("Bay-3", 20, 2000));
		
		for(ParkingMeter meter:meters) {
			threads.add(new Thread(meter));
		}
		
		Thread first = threads.get(0);
		System.out.println("State before start: " + first.getState());
		
		for(Thread t:threads) {
			t.start();
		}
		
		Thread.sleep(500);
		System.out.println("State after 500 ms: "+first.getState());
		
		for(Thread t:threads) {
			t.join();
		}
		System.out.println("State after join: "+first.getState());
		
		int total = 0;
		try {
			FileWriter writer = new FileWriter("parking_summary.txt",StandardCharsets.UTF_8);
			
			for(ParkingMeter meter :meters) {
				writer.write(meter.getBayName() +" fee: ₹"+meter.getFee()+"\n");
				total+=meter.getFee();
			}
			writer.write("Total collected: ₹"+total+"\n");
			
		} catch (IOException e) {
			System.out.println("Could not write summary: "+e.getMessage());
		}
		System.out.println("Total collected: ₹" + total);

	}

}
