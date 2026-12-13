
public class PasswordChecker {
	
	 // Task 1: six username/password pairs in two parallel arrays
	static String[] usernames = {"mallory", "bob", "zed", "alice", "dave", "carol"};
	static String[] passwords = {
	        "Secure@123",                 
	        "short1",                     
	        "password123",                 
	        "admin@123",                   
	        "ThisPasswordIsWayTooLong99", 
	        "Hello1234"                 
	    };
 	
	 // Task 1: returns "Accepted" or the reason for rejection
	static String validate(String p) {
		if(p.length() < 8) {
			return "Rejected: password is shorter than 8 characters";
		}
		if(p.length()>16) {
			return "Rejected: password is longer than 16 characters";
		}
		if(p.equals("password123") || p.equals("admin@123")) {
			return "Rejected: password is not allowed";
		}
		
		return "Accepted";
	}
	
	// Task 2: grade an accepted password (no regular expressions)
	static String grade(String p) {
		boolean hasUpper = false, hasDigit = false, hasSpecial = false;
		
		for(int i =0;i<p.length();i++) {
			char c = p.charAt(i);
			if(Character.isUpperCase(c)) {
				hasUpper = true;
			}
			if(Character.isDigit(c)) {
				hasDigit = true;
			}
			if(!Character.isLetterOrDigit(c)) {
				hasSpecial = true;
			}
		}
		int count = 0;
		if(hasUpper) count++;
		if(hasDigit) count++;
		if(hasSpecial) count++;
		
		if(count == 3) return "Strong";
		if(count == 2) return "Medium";
		return "Weak";
	}
	
	// Full result text for one password
	static String result(String p) {
		String v = validate(p);
		if(v.equals("Accepted")) {
			return v + " (" + grade(p) + ")";
		}
		return v;
	}
	
	// Task 3: username with a capital first letter
	static String capitalize(String name) {
		if(name.length() == 0) {
			return name;
		}
		return name.substring(0,1).toUpperCase()+name.substring(1);
	}
	
	// One report line, used by the report and the timing test
	static String reportLine(int i) {
		int k = i% usernames.length;
		return capitalize(usernames[k]) + " -> " + result(passwords[k]) + "\n";
	}
	
	public static void main(String[] args) {
		 // Tasks 1 and 2: check every pair in its original order
		 System.out.println("=== Password check (original order) ===");
		 for(int i=0;i<usernames.length;i++) {
			 System.out.println(usernames[i] + ": " + result(passwords[i]));
		 }
		 
		// Task 3: sort by username with compareTo() and a swap loop,
	    // swapping both arrays together so each password stays with its username
		 for(int i=0;i<usernames.length-1;i++) {
			 for(int j=0;j<usernames.length-1-i;j++) {
				 if(usernames[j].compareTo(usernames[j+1])>0) {
					 String tempUser = usernames[j];
					 usernames[j] = usernames[j+1];
					 usernames[j+1] = tempUser;
					 
					 String tempPass = passwords[j];
					 passwords[j] = passwords[j+1];
					 passwords[j+1] = tempPass;
				 }
			 }
		 }
		 
		// Build the whole report in one StringBuilder and print it once
		StringBuilder report = new StringBuilder();
		report.append("\n=== Report (sorted by username) ===\n");
		for(int i=0;i<usernames.length;i++) {
			report.append(capitalize(usernames[i]));
			report.append(" | ");
			report.append(passwords[i]);
			report.append(" | ");
			report.append(result(passwords[i]));
			report.append("\n");
		}
		System.out.println(report.toString());
		
		 // Task 4: timing test with 3,000 report lines
		final int LINES = 3000;
		
		long start = System.nanoTime();
		String s = "";
		for(int i=0;i<LINES;i++) {
			s+=reportLine(i);
		}
		long stringMs = (System.nanoTime() - start)/1000000;
		
		start = System.nanoTime();
		StringBuilder sb = new StringBuilder();
		for(int i=0;i<LINES;i++) {
			sb.append(reportLine(i));
		}
		long builderMs = (System.nanoTime() - start) / 1000000;
		
		start = System.nanoTime();
		StringBuffer sbuf = new StringBuffer();
		for(int i=0;i<LINES;i++) {
			sbuf.append(reportLine(i));
		}
		long bufferMs = (System.nanoTime() - start) / 1000000;
		
		 System.out.println("\n=== Timing for " + LINES + " lines ===");
	        System.out.println("String +=     : " + stringMs + " ms (length " + s.length() + ")");
	        System.out.println("StringBuilder : " + builderMs + " ms (length " + sb.length() + ")");
	        System.out.println("StringBuffer  : " + bufferMs + " ms (length " + sbuf.length() + ")");

	}

}
