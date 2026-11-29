/*
 * TASK 3:
 * Add a 2D array int[][] strikersOvers with 5 rows (overs) and 6 columns (balls),
 * holding the runs scored off each ball (0 to 6) by a second fictional team,
 * 'Surat Strikers'. Using nested loops, print it as a grid with each over's total
 * at the end of its row and the innings total below the grid.
 */
public class Task3 {

	public static void main(String[] args) {
		
		 String[] lionsBatters = {"Aarav", "Vihaan", "Ishaan", "Kabir", "Rohan", "Dev"};
	        int[] lionsRuns = {45, 12, 30, 8, 22, 15};

	        // ---- Ahmedabad Lions (from Task 1 and 2) ----
	        System.out.println("=== Ahmedabad Lions - 5 Over Match ===");
	        int lionsTotal = 0;
	        for (int i = 0; i < lionsBatters.length; i++) {
	            System.out.println(lionsBatters[i] + " scored " + lionsRuns[i] + " runs");
	            lionsTotal += lionsRuns[i];
	        }
	        System.out.println("Lions' total runs: " + lionsTotal);
	        
	     // ---- Surat Strikers: 5 overs x 6 balls ----
	     int[][] strikersOvers = {
	    		 {1, 0, 4, 6, 2, 1},
	             {0, 1, 6, 2, 4, 1},
	             {2, 4, 0, 6, 1, 3},
	             {6, 1, 2, 0, 4, 1},
	             {3, 2, 6, 1, 0, 4}
	     };   
	     
	     System.out.println("\n=== Surat Strikers - Ball by Ball ===");
	     System.out.println("Over   b1 b2 b3 b4 b5 b6 | Total");
	     
	     int strikersTotal = 0;
	     for(int over=0;over<strikersOvers.length;over++)
	     {
	    	 int overTotal = 0;
	    	 System.out.print("  " + (over + 1) + "    ");
	    	 for(int ball =0;ball<strikersOvers[over].length;ball++)
	    	 {
	    		 System.out.print(" "+strikersOvers[over][ball]+" ");
	    		 overTotal += strikersOvers[over][ball];
	    	 }
	    	 System.out.println("| " + overTotal);
	    	 strikersTotal +=overTotal;
	     }
	     System.out.println("Innings total: " + strikersTotal);

	}

}
