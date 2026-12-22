package walletSystem;
import java.util.List;
import java.util.Scanner;

public class Main {
	private static final Scanner sc = new Scanner(System.in);
	private static final WalletService service = new WalletService();
	
	public static void main(String[] args) {
		System.out.println("=== Digital Wallet ===");
		while(true) {
			System.out.println("\n1. Register\n2. Login\n3. Exit");
			int choice =readInt("Choose: ");
			switch (choice) {
			case 1 -> register();
			case 2 -> {
				User u = login();
				if(u!=null) walletMenu(u);
			}
			case 3 ->{
				System.out.println("Goodbye!");
                return;
			}
			default -> System.out.println("Invalid choice.");
		}	

	}

}
	private static void register() {
		String name = readLine("Username: ");
        String pass = readLine("Password: ");
        String error = service.register(name, pass);
        System.out.println(error == null ? "Account created. You can log in now." : "Error: " + error);
	}
	
	private static User login() {
		 String name = readLine("Username: ");
	     String pass = readLine("Password: ");
	     User u = service.login(name, pass);
	     if(u==null) System.out.println("Invalid username or password.");
	     else System.out.println("Welcome, " + u.getUsername() + "!");
	     return u;
	}
	
	private static void walletMenu(User user) {
		while(true) {
			System.out.println("\n--- " + user.getUsername() + "'s Wallet ---");
            System.out.println("1. Check balance\n2. Deposit\n3. Spend\n4. Transaction history\n5. Logout");
            int choice = readInt("Choose: ");
            
            switch (choice) {
			case 1-> System.out.printf("Balance: %.2f%n", user.getBalance());
			case 2->{
				double amt = readDouble("Amount to deposit: ");
				String note = readLine("Note (optional): ");
				if(user.deposit(amt, note.isBlank() ? "Deposit" : note))
					System.out.printf("Deposited %.2f. New balance: %.2f%n", amt, user.getBalance());
				else System.out.println("Invalid amount. It must be greater than 0.");
			}
			case 3 ->{
				double amt = readDouble("Amount to spend: ");
                String note = readLine("What for? ");
                if (user.spend(amt, note.isBlank() ? "Purchase" : note))
                    System.out.printf("Spent %.2f. New balance: %.2f%n", amt, user.getBalance());
                else if (amt <= 0) System.out.println("Invalid amount. It must be greater than 0.");
                else System.out.printf("Insufficient funds. Balance: %.2f%n", user.getBalance());
			}
			case 4 -> {
                List<Transaction> list = user.geTransactions();
                if (list.isEmpty()) System.out.println("No transactions yet.");
                else list.forEach(System.out::println);
            }
            case 5 -> {
                System.out.println("Logged out.");
                return;
            }
            default -> System.out.println("Invalid choice.");
		}
	}
}
	
	 // ---- input helpers (never crash on bad input) ----
	private static String readLine(String prompt) {
		System.out.print(prompt);
		return sc.hasNextLine() ? sc.nextLine().trim():"";
	}
	
	private static int readInt(String prompt) {
		try {
			return Integer.parseInt(readLine(prompt));
		}catch (NumberFormatException e) {
			return -1;
		}
	}
	
	private static double readDouble(String prompt) {
		try {
			double d = Double.parseDouble(readLine(prompt));
			return Double.isFinite(d) ? Math.round(d*100.0) / 100.0 :-1;
		}catch (NumberFormatException e) {
			return -1;
			// TODO: handle exception
		}
	}
}
