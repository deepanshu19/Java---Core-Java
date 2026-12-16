import java.io.FileWriter;
import java.io.IOException;

public class AddOrder {

	public static void main(String[] args) {
		 String order = "Divya Kapoor,Deluxe Thali,15,3550\n";
		 
		 FileWriter writer = null;
		 try {
			writer = new FileWriter("tiffin_orders.txt",true);// true = append
			writer.write(order);
			System.out.println("Order added.");
		} catch (IOException e) {
			 System.out.println("Error appending to file: " + e.getMessage());
		}finally {
			try {
				if(writer != null) {
					writer.close();
				}
			} catch (IOException e) {
				 System.out.println("Error closing file: " + e.getMessage());
			}
		}

	}

}
