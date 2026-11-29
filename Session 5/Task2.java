/*
 * TASK 2:
 * Extend 'ScoreCard.java' to print:
 *   - the Lions' total runs using an enhanced for loop,
 *   - the top scorer's name and runs using an indexed loop,
 *   - the average runs per batter as a double,
 *   - how many batters scored 30 or more.
 * Hint: Dividing two int values drops the decimals; cast one of them to double first.
 * Constraint: Do not use methods of the Arrays class; use loops.
 */
public class Task2 {

	public static void main(String[] args) {
		 String[] lionsBatters = {"Aarav", "Vihaan", "Ishaan", "Kabir", "Rohan", "Dev"};
	     int[] lionsRuns = {45, 12, 30, 8, 22, 15};

	     // Task 1 part: print each batter
	        System.out.println("=== Ahmedabad Lions - 5 Over Match ===");
	        for (int i = 0; i < lionsBatters.length; i++) {
	            System.out.println(lionsBatters[i] + " scored " + lionsRuns[i] + " runs");
	        }
	        
	     // Total runs using an enhanced for loop
	     int lionsTotal = 0;
	     
	     for(int runs:lionsRuns) {
	    	 lionsTotal += runs;
	     }
	     System.out.println("\nLions' total runs: " + lionsTotal);
	     
	  // Top scorer using an indexed loop
	     int topIndex = 0;
	     for(int i=1;i<lionsRuns.length;i++)
	     {
	    	 if(lionsRuns[i]>lionsRuns[topIndex])
	    	 {
	    		 topIndex = i;
	    	 }
	     }
	     System.out.println("Top scorer: " + lionsBatters[topIndex] + " with " + lionsRuns[topIndex] + " runs");
	     
	  // Average runs per batter (cast to double to keep decimals)
	     double average = (double) lionsTotal / lionsRuns.length;
	     System.out.println("Average runs per batter: " + average);
	     
	  // Count batters who scored 30 or more
	     int thirtyPlus = 0;
	     for(int runs:lionsRuns)
	     {
	    	 if(runs>=30)
	    	 {
	    		 thirtyPlus++;
	    	 }
	     }
	     System.out.println("Batters who scored 30 or more: " + thirtyPlus);

	}

}
