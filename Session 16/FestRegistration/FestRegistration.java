package FestRegistration;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class FestRegistration {
	
	static void printList(String heading, List<Participant> list) {
		System.out.println("\n=== " + heading + " ===");
		System.out.println("Size: "+list.size());
		for(Participant p:list) {
			System.out.println(p);
		}
	}
	
	public static void main(String[] args) {
		 // ---------------------------------------------------------------
        // TASK 1: store 8 participants in an ArrayList and print them
        // ---------------------------------------------------------------
		List<Participant> demo = new ArrayList<>();
		demo.add(new Participant("FEST-101", "Aarav Mehta",    "LD College, Ahmedabad",       "Quiz",   200));
		 demo.add(new Participant("FEST-102", "Diya Sharma",    "Fergusson College, Pune",     "Debate", 150));
	        demo.add(new Participant("FEST-103", "Rohan Iyer",     "Loyola College, Chennai",     "Dance",  500));
	        demo.add(new Participant("FEST-104", "Sneha Reddy",    "Osmania University, Hyderabad","Quiz",  100));
	        demo.add(new Participant("FEST-105", "Kabir Singh",    "St. Stephen's, Delhi",        "Debate", 300));
	        demo.add(new Participant("FEST-106", "Meera Nair",     "Christ University, Bengaluru","Dance",  450));
	        demo.add(new Participant("FEST-107", "Vikram Joshi",   "Presidency College, Kolkata", "Quiz",   250));
	        demo.add(new Participant("FEST-108", "Ananya Das",     "Symbiosis College, Pune",     "Debate", 350));
	        
	        printList("TASK 1: Initial 8 participants", demo);
	        
	        // ---------------------------------------------------------------
	        // TASK 2: add(0, p), remove(int) found via get(i)+equals, set(i, p)
	        // ---------------------------------------------------------------
	        
	     // (a) walk-in participant goes to the front of the list
	        Participant walkIn = new Participant("FEST-109", "Ishaan Kapoor", "NMIMS, Mumbai", "Dance", 400);
	        demo.add(0,walkIn);
	        printList("TASK 2a: After walk-in added at index 0", demo);
	        
	     // (b) a participant withdraws: find by name with a loop, then remove(int)
	        String withdrawing = "Kabir Singh";
	        for(int i=0;i<demo.size();i++) {
	        	if(demo.get(i).getName().equals(withdrawing)) {
	        		demo.remove(i);
	        		break;
	        	}
	        }
	        printList("TASK 2b: After " + withdrawing + " withdrew", demo);
	        
	     // (c) correct one record (e.g. wrong college/fee entered) using set()
	        Participant corrected = new Participant("FEST-104", "Sneha Reddy", "JNTU, Hyderabad", "Quiz", 120);
	        demo.set(4, corrected);
	        printList("TASK 2c: After correcting a record with set()", demo);
	        
	        // ---------------------------------------------------------------
	        // TASK 3 + 4: 10 registration attempts (2 duplicate IDs)
	        //   - ids tracked in HashSet<String>; list.contains() NOT used
	        //   - colleges tracked in a second HashSet<String>
	        // ---------------------------------------------------------------
	        Participant[] attempts = {
	        		new Participant("FEST-201", "Aarav Mehta",  "LD College, Ahmedabad",        "Quiz",   200),
	                new Participant("FEST-202", "Diya Sharma",  "Fergusson College, Pune",      "Debate", 150),
	                new Participant("FEST-203", "Rohan Iyer",   "Loyola College, Chennai",      "Dance",  500),
	                new Participant("FEST-204", "Sneha Reddy",  "Osmania University, Hyderabad","Quiz",   100),
	                new Participant("FEST-202", "Tanvi Patel",  "VJTI, Mumbai",                 "Dance",  300),   // duplicate ID
	                new Participant("FEST-205", "Meera Nair",   "Christ University, Bengaluru", "Dance",  450),
	                new Participant("FEST-206", "Vikram Joshi", "Presidency College, Kolkata",  "Quiz",   250),
	                new Participant("FEST-203", "Neha Verma",   "Miranda House, Delhi",         "Debate", 350),   // duplicate ID
	                new Participant("FEST-207", "Ananya Das",   "Symbiosis College, Pune",      "Debate", 350),
	                new Participant("FEST-208", "Kabir Singh",  "St. Stephen's, Delhi",         "Quiz",   400)
	        };
	        
	        List<Participant> registrations = new ArrayList<>();
	        HashSet<String> usedIds = new HashSet<>();
	        HashSet<String> colleges = new HashSet<>();
	        
	        System.out.println("\n=== TASK 3: Registering " + attempts.length + " participants ===");
	        for(Participant p :attempts) {
	        	// add() returns false if the id is already in the set
	        	if(usedIds.add(p.getParticipantId())) {
	        		registrations.add(p);
	        		colleges.add(p.getCollege());
	        		System.out.println("Registered: " + p.getParticipantId() + " - " + p.getName());
	        	}else {
	        		System.out.println("Duplicate ID: " + p.getParticipantId() + " (" + p.getName() + " not registered)");
	        	}
	        }
	        
	        printList("Final registrations", registrations);  
	        
	        // ---------------------------------------------------------------
	        // TASK 4: summary statistics
	        // ---------------------------------------------------------------
	        int totalFees = 0;
	        Participant highest = registrations.get(0);
	        for(Participant p:registrations) {
	        	totalFees += p.getFee();
	        	if(p.getFee()>highest.getFee()) {
	        		highest = p;
	        	}
	        }
	        
	        System.out.println("\n=== TASK 4: Summary ===");
	        System.out.println("Distinct colleges     : "+colleges.size());
	        System.out.println("Final registrations   : "+registrations.size());
	        System.out.println("Total fees collected  : Rs."+totalFees);
	        System.out.println("Highest fee paid by   : "+highest.getName()+" ("+highest.getParticipantId()+ ", Rs."+highest.getFee()+")");
	        
	}

}
