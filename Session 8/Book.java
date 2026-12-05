/*
 * Book.java
 * Fields: bookId, title, author, price, copiesAvailable
 * Constructors: default, parameterized, copy
 * Methods: issueBook() / issueBook(int), returnBook, calculateFine,
 *          totalCopies (static)
 */
public class Book {
	int bookId;
	String title;
	String author;
	double price;
	int copiesAvailable;
	
	// Static member: belongs to the class, not to any one book
		static String libraryName = "Sabarmati Central Library";
		
	// Default constructor (written by hand because other constructors exist)	
		Book(){
			this.bookId = 0;
			this.title = "Untitled";
			this.author = "Unknown";
			this.price = 0;
			this.copiesAvailable = 1;
		}
		
		// Parameterized constructor: parameters are named like the fields
		Book(int bookId,String title, String author, double price, int copiesAvailable){
			this.bookId = bookId;
			this.title = title;
			this.author = author;
			this.price = price;
			this.copiesAvailable = copiesAvailable;
		}
		
		// Copy constructor: copies all five fields
		Book(Book other){
			this.bookId = other.bookId;
			this.title = other.title;
			this.author = other.author;
			this.price = other.price;
			this.copiesAvailable = other.copiesAvailable;
		}
		
		// Issues one copy by reusing issueBook(int)
		boolean issueBook() {
			return issueBook(1);
		}
		
		// Issues 'copies' copies only when enough are available
		boolean issueBook(int copies) {
			if(copies >0 && copiesAvailable >= copies) {
				copiesAvailable = copiesAvailable - copies;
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
