package PgAllotment;

public class PgDesk {

	// Part 3: checked exception, so the method must declare it with throws
	static void validateAge(int age) throws InvalidAgeException {
		if(age<17 || age>60) {
			throw new InvalidAgeException(age);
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
			 }catch(RoomFullException  e) {
				 System.out.println(e.getMessage());
			 }
		 }
		 
		 
		 // ---------- Part 2: InvalidAgeException with getAge() ----------
		 System.out.println("\n=== Part 2: Validate ages ===");
		 int[] testAges = {16,21,61};
		 for(int age:testAges) {
			 try {
				 validateAge(age);
				 System.out.println("Age " + age + " is valid");
			 }catch(InvalidAgeException e) {
				 System.out.println("Age " + e.getAge() + " is not allowed (17 to 60)");
			 }
		 }
		 
		  // ---------- Part 3: process 8 applications ----------
	     System.out.println("\n=== Part 3: Process applications ===");
		 PgRoom room101 = new PgRoom(101, 2);
		 PgRoom room102 = new PgRoom(102, 1);
		 
		 String[] applications = {
		            "101:21",   
		            "102:25",   
		            "101:30",   
		            "101:19",   
		            "102:61",   
		            "abc:22",   
		            "102",      
		            "102:40"  
		        };
		 
		 int allotted =0,roomFull =0,invalidAge =0,nonNumeric=0,missingAge=0,other =0;
		 
		 int n =0;
		 
		 for(String entry : applications) {
			 n++;
			 try {
				 String[] parts = entry.split(":");
				 int roomNo = Integer.parseInt(parts[0]);
				 int age = Integer.parseInt(parts[1]);
				 validateAge(age);
				 
				 PgRoom room =(roomNo == 101)?room101:room102;
				 room.allotBed();
				 
				 allotted++;
				 System.out.println("Allotted: " + entry);
			 }catch (RoomFullException e) {
				roomFull++;
				System.out.println("Room full: " + entry + " -> " + e.getMessage());
			}catch (InvalidAgeException e) {
				invalidAge++;
				 System.out.println("Invalid age: " + entry + " -> Age " + e.getAge() + " is not allowed (17 to 60)");
			}catch (NumberFormatException e) {
				nonNumeric++;
				System.out.println("Non-numeric: " + entry + " -> " + e.getMessage());
			}catch (ArrayIndexOutOfBoundsException e) {
				missingAge++;
				System.out.println("Missing age: " + entry + " -> " + e.getMessage());
			}catch (Exception e) {
				 other++;
	             System.out.println("Unexpected error: " + entry + " -> " + e.getMessage());
			}finally {
                System.out.println("Application " + n + " processed");
            }
		 }
		 
		 	System.out.println("\nAllotted: " + allotted);
	        System.out.println("Room full: " + roomFull);
	        System.out.println("Invalid age: " + invalidAge);
	        System.out.println("Non-numeric: " + nonNumeric);
	        System.out.println("Missing age: " + missingAge);
	        System.out.println("Other errors: " + other);
	}

}
