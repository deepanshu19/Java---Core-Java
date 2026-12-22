package walletSystem;
import java.util.HashMap;
import java.util.Map;

public class WalletService {
	private final Map<String, User> users = new HashMap<>();
	
	public String register(String username,String password) {
		if(username == null || !username.matches("[A-Za-z0-9_]{3,15}")) {
			return "Username must be 3-15 characters (letters, digits, underscore).";
		}
		if(password == null || password.length()<4) {
			 return "Password must be at least 4 characters.";
		}
		String key = username.toLowerCase();
		if(users.containsKey(key)) {
			return "Username already taken.";
		}
		users.put(key, new User(username,password));
		return null;
	}
	
	public User login(String username,String password) {
		User user = users.get(username.toLowerCase());
		if(user!=null &&user.checkPassword(password)) {
			return user;
		}
		return null;
	}
}
