import java.io.FileReader;
import java.io.IOException;

public class ReadOrders {

	public static void main(String[] args) {
		FileReader reader = null;
		int lineBreaks = 0;
		try {
			reader = new FileReader("tiffin_orders.txt");
			int ch;
			while ((ch=reader.read()) != -1) {
				System.out.print((char) ch);
				if(ch == '\n') {
					lineBreaks++;
				}
			}
			System.out.println("Number of orders: "+lineBreaks);
		} catch (IOException e) {
			System.out.println("Error reading file: " + e.getMessage());
		}finally {
			try {
				if(reader!=null) {
					reader.close();
				}
			}catch(IOException e) {
				 System.out.println("Error closing file: " + e.getMessage());
			}
		}

	}

}
