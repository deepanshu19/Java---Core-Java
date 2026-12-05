/*
 * Member.java
 * Fields: memberId, memberName, city, booksIssued
 * Method: borrow(Book)
 */
public class Member {
	int memberId;
	String memberName;
	String city;
	int booksIssued;

	// Issues the book if a copy exists and raises booksIssued only then
	void borrow(Book book) {
		if (book.issueBook()) {
			booksIssued = booksIssued + 1;
			System.out.println("Issued: " + book.title);
		} else {
			System.out.println("Not available: " + book.title);
		}
	}
}