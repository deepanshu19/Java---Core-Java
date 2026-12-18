package HardwareStock;

public class Item implements Comparable<Item>{
	private String itemCode;
	private String name;
	private double price;
	private int quantity;
	
	public Item(String itemCode, String name, double price, int quantity) {
		this.itemCode = itemCode;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	
	public String getItemCode() {
		return itemCode;
	}
	
	public String getName() {
		return name;
	}
	
	public double getPrice() {
		return price;
	}
	
	public int getQuantity() {
		return quantity;
	}
	
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	@Override
	public int compareTo(Item other) {
		return Double.compare(this.price, other.price);
	}
	
	@Override
	public String toString() {
		return String.format("%s | %-18s | Rs. %8.2f | Qty: %d",
                itemCode, name, price, quantity);
	}
}
