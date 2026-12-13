package PgAllotment;

public class PgDesk {

	// Part 3: checked exception, so the method must declare it with throws
	static void validateAge(int age) throws Exception{
		if(age<17 || age>60) {
			throw new Exception("Age must be 17 to 60");
		}
	}
	
	public static void main(String[] args) {
		// ---------- Part 1: allot 3 beds in a room of capacity 2 ----------
		 System.out.println("=== Part 1: Allot 3 beds in a room of capacity 2 ===");
		 PgRoom testRoom = new PgRoom(100, 2);
		 for(int i=1;i<=3;i++) {
			 try {
				 testRoom.allotBed();
				 System.out.println("Bed "+i+" alloted in room "+testRoom.roomNo);
			 }catch(IllegalStateException e) {
				 System.out.println(e.getMessage());
			 }
		 }
		 
		// ---------- Part 2: parse raw applications ----------
		 System.out.println("\n=== Part 2: Parse raw applications ===");
		 String[] raw = {"101:21", "abc:19", "102:two", "102:25", "101:30", "101:18"};
		 for(String entry: raw) {
			 try {
				 String[] parts = entry.split(":");
				 int room = Integer.parseInt(parts[0]);
				 int age = Integer.parseInt(parts[1]);
				 System.out.println("Parsed: room " + room + ", age " + age);
 			 }catch(NumberFormatException e) {
				 System.out.println("Skipped bad entry: " + entry);
			 }
		 }
		 
		 // ---------- Part 3: validate ages 16, 21 and 61 ----------
		 System.out.println("\n=== Part 3: Validate ages ===");
		 int[] testAges = {16,21,61};
		 for(int age:testAges) {
			 try {
				 validateAge(age);
				 System.out.println("Age " + age + " is valid");
			 }catch(Exception e) {
				 System.out.println("Age " + age + ": " + e.getMessage());
			 }
		 }
		 
		// ---------- Part 4: full processing with try-catch-finally ----------
		 System.out.println("\n=== Part 4: Process applications ===");
		 PgRoom room101 = new PgRoom(101, 2);
		 PgRoom room102 = new PgRoom(102, 1);
		 
		 String[] applications = {
		            "101:21",  
		            "102:25",   
		            "101:30",   
		            "101:19",   
		            "abc:22",   
		            "102:two", 
		            "101:16"   
		        };
		 
		 int allotted = 0;
		 int rejected = 0;
		 int n = 0;
		 
		 for(String entry:applications) {
			 n++;
			 try {
				 String[] parts = entry.split(":");
				 int roomNo = Integer.parseInt(parts[0]);
				 int age = Integer.parseInt(parts[1]);
				 validateAge(age);
				 
				 PgRoom room = (roomNo == 101) ? room101:room102;
				 room.allotBed();
				 
				 allotted++;
				 System.out.println("Allotted: "+entry);
			 }catch (Exception e) {
				rejected++;
				 System.out.println("Rejected " + entry + " -> " + e.getMessage());
			}finally {
				System.out.println("Application " + n + " processed");
			}
		 }
		 
		 System.out.println("\nTotal allotted: " + allotted);
	     System.out.println("Total rejected: " + rejected);
	}

}
