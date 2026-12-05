/*
 * Member.java
 * Fields: memberId, memberName, city, booksIssued
 * Constructors: Member(String), Member(String, String)
 * Method: borrow(Book)
 */
public class Member {
	int memberId;
	String memberName;
	String city;
	int booksIssued;
	
	// Next id to hand out; shared by the whole class
	static int nextId = 1001;
	
	// City not given: hands over to the two-argument constructor
	Member(String memberName){
		this(memberName, "Not given");
	}
	
	// Sets both name and city, and gives the id automatically
	Member(String memberName, String city){
		this.memberName = memberName;
		this.city = city;
		this.memberId = nextId;
		nextId = nextId +1;
		this.booksIssued = 0;
	}
	
	// Issues the book if a copy exists and raises booksIssued only then
	void borrow(Book book) {
		if(book.issueBook()) {
			booksIssued = booksIssued + 1;
			System.out.println("Issued: " + book.title);
		}else {
			System.out.println("Not available: " + book.title);
		}
	}
}
