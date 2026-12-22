package walletSystem;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
	public enum Type {DEPOSIT,SPEND}
	
	private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	
	private final Type type;
	private final double amount;
	private final String description;
	private final double balanceAfter;
	private final LocalDateTime timestamp;
	
	public Transaction(Type type, double amount, String description, double balanceAfter) 	{
		this.type = type;
		this.amount = amount;
		this.description = description;
		this.balanceAfter = balanceAfter;
		this.timestamp = LocalDateTime.now();
	}
	
	public Type getType() {return type;}

	public double getAmount() {
		return amount;
	}

	public String getDescription() {
		return description;
	}

	public double getBalanceAfter() {
		return balanceAfter;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	
	@Override
	public String toString() {
		String sign = (type == Type.DEPOSIT) ? "+":"-";
		return String.format("%s | %-7s | %s%10.2f | Balance: %10.2f | %s",
                timestamp.format(FMT), type, sign, amount, balanceAfter, description);
	}
	
}
