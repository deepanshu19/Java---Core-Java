package HardwareStock;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class HardwareStock {

	public static void main(String[] args) {
		// ---------- Task 1 + 2: store 8 items (LinkedHashMap keeps insertion order) ----------
		Map<String, Item> stock = new LinkedHashMap<>();
		stock.put("HW-101", new Item("HW-101", "Claw Hammer", 450.00, 30));
		stock.put("HW-102", new Item("HW-102", "Screwdriver Set", 320.50, 8));
	    stock.put("HW-103", new Item("HW-103", "Adjustable Wrench", 275.00, 0));
	    stock.put("HW-104", new Item("HW-104", "Measuring Tape 5m", 95.00, 5));
	    stock.put("HW-105", new Item("HW-105", "Cordless Drill", 3499.99, 4));
	    stock.put("HW-106", new Item("HW-106", "Hand Saw", 380.00, 0));
	    stock.put("HW-107", new Item("HW-107", "Safety Gloves", 60.00, 45));
	    stock.put("HW-108", new Item("HW-108", "Steel Nails (1kg)", 110.00, 10));
	
	    
	    // ---------- Task 1: lookups with get() ----------
	    System.out.println("=== Lookups ===");
	    String[] lookups = {"HW-101", "HW-105", "HW-999"};
	    for(String code:lookups) {
	    	Item found = stock.get(code);
	    	if(found!=null) {
	    		System.out.println("Found: " + found);
	    	}else {
	    		System.out.println(code + " -> Item not found");
	    	}
	    }
	    
	 // Raise quantity by 25 after checking with containsKey()
	    String restockCode = "HW-102";
	    if(stock.containsKey(restockCode)) {
	    	Item item = stock.get(restockCode);
	    	System.out.println("\nBefore restock: " + item);
	    	item.setQuantity(item.getQuantity()+25);
	    	System.out.println("After restock: "+item);
	    }
	    
	 // ---------- Task 2: full stock via entrySet() ----------
	    System.out.println("\n=== Full Stock (insertion order) ===");
	    for(Map.Entry<String, Item> entry:stock.entrySet()) {
	    	Item item = entry.getValue();
	    	System.out.printf("Code: %s | Name: %-18s | Price: %8.2f | Quantity: %d%n",
	                    entry.getKey(), item.getName(), item.getPrice(), item.getQuantity());
	    }
	    
	 // ---------- Task 3: remove out-of-stock items using an Iterator ----------
	    System.out.println("\n=== Removing out-of-stock items ===");
	    System.out.println("Map size before: "+stock.size());
	    
	    List<String> outOfStock = new ArrayList<>();
	    for(Map.Entry<String, Item> entry:stock.entrySet()) {
	    	
	    	if(entry.getValue().getQuantity() == 0) {
	    		 outOfStock.add(entry.getKey());
	    	}
	    }
	    for(String code : outOfStock) {
	    	System.out.println("Removing: "+code+" ("+stock.get(code).getName()+")");
    		stock.remove(code);
	    }
	    System.out.println("Map size after: " + stock.size());
	    
	    // ---------- Task 4: restock report ----------
	    List<Item> restockList = new ArrayList<>();
	    for(Map.Entry<String, Item> entry:stock.entrySet()) {
	    	if(entry.getValue().getQuantity()<=10) {
	    		restockList.add(entry.getValue());
	    	}
	    }
	    
	    Collections.sort(restockList);// uses Item.compareTo -> cheapest first
	    
	    System.out.println("\n=== Restock Report (qty <= 10, cheapest first) ===");
	    for(Item item:restockList) {
	    	System.out.println(item);
	    }
	    System.out.println("Items needing restock: " + restockList.size());
	}

}
