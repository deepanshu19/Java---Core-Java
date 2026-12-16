import java.io.FileWriter;
import java.io.IOException;

public class TiffinOrderBook {
	public static void main(String[] args) {
		
		 // Each order: customer,plan,days,amount (amounts between 1000 and 5000)
		String[] orders = {
				"Asha Patel,Veg Thali,26,3640\n",
	            "Rohan Mehta,Jain Thali,20,3200\n",
	            "Priya Shah,Gujarati Thali,30,4500\n",
	            "Kiran Desai,Light Meal,15,1500\n",
	            "Neha Joshi,Deluxe Thali,28,4900\n",
	            "Vikram Rao,Dal Rice Combo,10,1200\n"	
		};
		
		FileWriter writer = null;
		try {
			writer = new FileWriter("tiffin_orders.txt");
			for(String order:orders) {
				writer.write(order);  // write() does not add a line break
			}
			System.out.println("6 orders saved to tiffin_orders.txt");
		} catch (IOException e) {
			System.out.println("Error writing file: "+ e.getMessage());
		}finally {
			try {
				if(writer != null) {
					writer.close();
				}
			} catch (IOException e) {
				System.out.println("Error closing file:" + e.getMessage());
			}
		}
	}
}
