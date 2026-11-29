/*
 * TASK 1:
 * Write 'ScoreCard.java' for a 5-over match of a fictional team, 'Ahmedabad Lions'.
 * Store 6 batter names in a String[] and their runs (each between 0 and 60) in an int[],
 * both initialised with curly braces, and print each batter's name and runs with a
 * for loop that uses the array's length.
 */
public class Task1 {

	public static void main(String[] args) {
		String[] lionBatters = {"Aarav","Vihaan","Ishaan", "Kabir", "Rohan", "Dev"}; 
		 int[] lionRuns = {45,12,30,8,22,15};
		 
		 System.out.println("=== Ahmedabad Lions - 5 Over Match ===");
		 
		 for(int i=0;i<lionBatters.length;i++)
		 {
			 System.out.println(lionBatters[i]+" scored "+lionRuns[i]+" runs");
		 }
	}

}
