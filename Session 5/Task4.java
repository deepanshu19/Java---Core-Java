/*
 * TASK 4:
 * Finish 'ScoreCard.java' by comparing the Lions' total with the Strikers' total and
 * printing 'Ahmedabad Lions won by X runs', 'Surat Strikers won by X runs' or
 * 'Match tied'. Create three sets of data, one for each result, run the program for
 * each, and paste the three outputs as a comment at the end of the file.
 *
 */
public class Task4 {

	public static void main(String[] args) {
		String[] lionsBatters =  {"Aarav", "Vihaan", "Ishaan", "Kabir", "Rohan", "Dev"};
		
		 // ---------- DATA SET 1: Lions win ----------
		int[] lionsRuns = {45,12,30,8,22,15};
		int[][] strikersOvers = {
	            {1, 0, 4, 6, 2, 1},
	            {0, 1, 6, 2, 4, 1},
	            {2, 4, 0, 6, 1, 3},
	            {6, 1, 2, 0, 4, 1},
	            {3, 2, 6, 1, 0, 4}
	        };
		
		 // ---------- DATA SET 2: Strikers win ----------
        // int[] lionsRuns = {25, 18, 5, 12, 20, 10};
        // int[][] strikersOvers = {
        //     {4, 6, 1, 0, 2, 4},
        //     {1, 6, 4, 2, 0, 6},
        //     {2, 1, 6, 4, 4, 1},
        //     {6, 0, 1, 6, 2, 3},
        //     {4, 4, 6, 1, 6, 2}
        // };

        // ---------- DATA SET 3: Match tied ----------
        // int[] lionsRuns = {30, 25, 15, 10, 5, 5};
        // int[][] strikersOvers = {
        //     {3, 4, 2, 6, 1, 2},
        //     {6, 0, 4, 1, 5, 2},
        //     {1, 1, 6, 4, 0, 6},
        //     {2, 6, 3, 0, 4, 3},
        //     {4, 2, 1, 5, 3, 3}
        // };
		
		// ---------- Ahmedabad Lions ----------
		
		 System.out.println("=== Ahmedabad Lions - 5 Over Match ===");
	        for (int i = 0; i < lionsBatters.length; i++) {
	            System.out.println(lionsBatters[i] + " scored " + lionsRuns[i] + " runs");
	        }

	        int lionsTotal = 0;
	        for (int runs : lionsRuns) {
	            lionsTotal += runs;
	        }
	        System.out.println("Lions' total runs: " + lionsTotal);

	        int topIndex = 0;
	        for (int i = 1; i < lionsRuns.length; i++) {
	            if (lionsRuns[i] > lionsRuns[topIndex]) {
	                topIndex = i;
	            }
	        }
	        System.out.println("Top scorer: " + lionsBatters[topIndex] + " with " + lionsRuns[topIndex] + " runs");

	        double average = (double) lionsTotal / lionsRuns.length;
	        System.out.println("Average runs per batter: " + average);

	        int thirtyPlus = 0;
	        for (int runs : lionsRuns) {
	            if (runs >= 30) {
	                thirtyPlus++;
	            }
	        }
	        System.out.println("Batters who scored 30 or more: " + thirtyPlus);
	        
	     // ---------- Surat Strikers ----------
	        System.out.println();
	        System.out.println("=== Surat Strikers - Ball by Ball ===");
	        System.out.println("Over   b1 b2 b3 b4 b5 b6 | Total");
	        int strikersTotal = 0;
	        for (int over = 0; over < strikersOvers.length; over++) {
	            int overTotal = 0;
	            System.out.print("  " + (over + 1) + "    ");
	            for (int ball = 0; ball < strikersOvers[over].length; ball++) {
	                System.out.print(" " + strikersOvers[over][ball] + " ");
	                overTotal += strikersOvers[over][ball];
	            }
	            System.out.println("| " + overTotal);
	            strikersTotal += overTotal;
	        }
	        System.out.println("Innings total: " + strikersTotal);
	        
	     // ---------- Result ----------
	        System.out.println();
	        System.out.println("=== Result ===");
	        if(lionsTotal > strikersTotal)
	        {
	        	System.out.println("Ahmedabad Lions won by " + (lionsTotal - strikersTotal) + " runs");
	        } else if (strikersTotal > lionsTotal) {
	            System.out.println("Surat Strikers won by " + (strikersTotal - lionsTotal) + " runs");
	        } else {
	            System.out.println("Match tied");
	        }
		
	}

}
