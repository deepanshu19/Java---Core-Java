/*
 * Book.java
 * Fields: bookId, title, author, price, copiesAvailable
 * Methods: issueBook, returnBook, calculateFine, totalCopies (static)
 */
public class Book {
	int bookId;
	String title;
	String author;
	double price;
	int copiesAvailable;

	// Static member: belongs to the class, not to any one book
	static String libraryName = "Sabarmati Central Library";

	// Reduces copiesAvailable by 1; true only if a copy was available
	boolean issueBook() {
		if (copiesAvailable > 0) {
			copiesAvailable = copiesAvailable - 1;
			return true;
		}
		return false;
	}

	// Raises copiesAvailable by 1
	void returnBook() {
		copiesAvailable = copiesAvailable + 1;
	}

	// Rs.0 for 0 days, Rs.2/day for the first 7 days, Rs.5/day after that
	double calculateFine(int daysLate) {
		if (daysLate <= 0) {
			return 0;
		}
		if (daysLate <= 7) {
			return daysLate * 2;
		}
		return 7 * 2 + (daysLate - 7) * 5;
	}

	// Total copies on a shelf
	static int totalCopies(Book[] shelf) {
		int total = 0;
		for (int i = 0; i < shelf.length; i++) {
			total = total + shelf[i].copiesAvailable;
		}
		return total;
	}
}