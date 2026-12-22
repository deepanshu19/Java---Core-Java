package walletSystem;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.List;

public class User {
	private final String username;
	private final String salt;
	private final String passwordHash;
	private double balance;
	private final List<Transaction> transactions = new ArrayList<>();
	
	public User(String username,String rawPassword) {
		this.username = username;
		this.salt = generateSalt();
		this.passwordHash = hash(rawPassword, salt);
		this.balance = 0.0;
	}
	
	public String getUsername() { return username; }

    public double getBalance() { return balance; }
    
    /** Read-only view so outside code cannot modify history directly. */
    public List<Transaction> geTransactions(){
    	return Collections.unmodifiableList(transactions);
    }
    
    public boolean checkPassword(String rawPassword) {
    	return passwordHash.equals(hash(rawPassword,salt));
    }
    
    public boolean deposit(double amount,String description) {
    	if(amount<=0) return false;
    	balance+=amount;
    	transactions.add(new Transaction(Transaction.Type.DEPOSIT, amount, description, amount));
    	return true;
    }
    
    public boolean spend(double amount,String description) {
    	if(amount<=0 || amount>balance) return false;
    	balance-=amount;
    	transactions.add(new Transaction(Transaction.Type.SPEND, amount, description, balance));
    	return true;
    }
    
    private static String generateSalt() {
    	byte[] bytes = new byte[16];
    	new SecureRandom().nextBytes(bytes);
    	return Base64.getEncoder().encodeToString(bytes);
    }
    
    private static String hash(String password,String salt) {
    	try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			byte[] digest = md.digest((salt+password).getBytes(StandardCharsets.UTF_8));
			return Base64.getEncoder().encodeToString(digest);
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException("SHA-256 not available", e);
		}
    }
}
