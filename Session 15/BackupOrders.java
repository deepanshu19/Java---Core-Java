import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BackupOrders {

	public static void main(String[] args) {
		FileInputStream in = null;
		FileOutputStream out = null;
		int count = 0;
		try {
			in = new FileInputStream("tiffin_orders.txt");
			out = new FileOutputStream("tiffin_backup.txt");
			int b;
			while((b=in.read())!=-1) {
				out.write(b);
				count++;
			}
			System.out.println("Backup complete: " + count + " bytes copied to tiffin_backup.txt");
		} catch (IOException e) {
			System.out.println("Error during backup: " + e.getMessage());
		}finally {
			try {
				if(in!=null) {
					in.close();
				}
			} catch (IOException e) {
				 System.out.println("Error closing input: " + e.getMessage());
			}
			try {
				if(out!=null) {
					out.close();
				}
			} catch (IOException e) {
				System.out.println("Error closing output: " + e.getMessage());
			}
		}

	}

}
