
public class LibraryDesk {

	public static void main(String[] args) {
		/* =====================================================================
		 * TASK 1
		 * Create 3 Book objects with `new`, set their fields with the dot
		 * operator, and print each book on one line.
		 * ===================================================================== */

		System.out.println("===== TASK 1: THREE BOOKS =====");

		Book b1 = new Book();
		Book b2 = new Book();
		Book b3 = new Book();

		b1.bookId = 101;
		b1.title = "The Silent Monsoon";
		b1.author = "Aarav Mehta";
		b1.price = 320.0;
		b1.copiesAvailable = 3;

		b2.bookId = 102;
		b2.title = "Echoes of Saffron Hills";
		b2.author = "Nisha Kapoor";
		b2.price = 450.0;
		b2.copiesAvailable = 5;

		b3.bookId = 103;
		b3.title = "The Last Lantern Maker";
		b3.author = "Devansh Rao";
		b3.price = 275.0;
		b3.copiesAvailable = 1;

		System.out.println(b1.bookId + " | " + b1.title + " | " + b1.author
				+ " | Rs." + b1.price + " | Copies: " + b1.copiesAvailable);
		System.out.println(b2.bookId + " | " + b2.title + " | " + b2.author
				+ " | Rs." + b2.price + " | Copies: " + b2.copiesAvailable);
		System.out.println(b3.bookId + " | " + b3.title + " | " + b3.author
				+ " | Rs." + b3.price + " | Copies: " + b3.copiesAvailable);

		/* =====================================================================
		 * TASK 2
		 * Keep 6 books in a Book[] array, print the shelf with a loop, then
		 * print the total value of the shelf (price x copies for every book).
		 * ===================================================================== */

		System.out.println();
		System.out.println("===== TASK 2: LIBRARY SHELF =====");

		Book[] shelf = new Book[6];

		shelf[0] = new Book();
		shelf[0].bookId = 101;
		shelf[0].title = "The Silent Monsoon";
		shelf[0].author = "Aarav Mehta";
		shelf[0].price = 320.0;
		shelf[0].copiesAvailable = 3;

		shelf[1] = new Book();
		shelf[1].bookId = 102;
		shelf[1].title = "Echoes of Saffron Hills";
		shelf[1].author = "Nisha Kapoor";
		shelf[1].price = 450.0;
		shelf[1].copiesAvailable = 5;

		shelf[2] = new Book();
		shelf[2].bookId = 103;
		shelf[2].title = "The Last Lantern Maker";
		shelf[2].author = "Devansh Rao";
		shelf[2].price = 275.0;
		shelf[2].copiesAvailable = 1;   // single copy - issued in Task 4, request 1

		shelf[3] = new Book();
		shelf[3].bookId = 104;
		shelf[3].title = "Rivers Beneath the Moon";
		shelf[3].author = "Kavya Iyer";
		shelf[3].price = 580.0;
		shelf[3].copiesAvailable = 4;

		shelf[4] = new Book();
		shelf[4].bookId = 105;
		shelf[4].title = "Paper Kites of Surat";
		shelf[4].author = "Rohan Desai";
		shelf[4].price = 150.0;
		shelf[4].copiesAvailable = 2;

		shelf[5] = new Book();
		shelf[5].bookId = 106;
		shelf[5].title = "A Map of Forgotten Villages";
		shelf[5].author = "Ishita Bose";
		shelf[5].price = 390.0;
		shelf[5].copiesAvailable = 3;

		double totalValue = 0;

		for (int i = 0; i < shelf.length; i++) {
			System.out.println(shelf[i].bookId + " | " + shelf[i].title + " | " + shelf[i].author
					+ " | Rs." + shelf[i].price + " | Copies: " + shelf[i].copiesAvailable);

			totalValue = totalValue + shelf[i].price * shelf[i].copiesAvailable;
		}

		System.out.println("-------------------------");
		System.out.println("Total value of the shelf: Rs." + totalValue);

		/* =====================================================================
		 * MEMBERS (constructors)
		 * Four members, two with each constructor. Ids are given automatically
		 * from Member.nextId, so they are 1001 to 1004. Meena and Rahul are
		 * reused by the later borrowing tasks.
		 * ===================================================================== */
		System.out.println();
		System.out.println("===== MEMBERS: AUTOMATIC IDS =====");

		Member meena = new Member("Meena Trivedi", "Ahmedabad");   // two-argument constructor
		Member rahulMember = new Member("Rahul Shah", "Surat");    // two-argument constructor
		Member anita = new Member("Anita Verma");                  // name-only constructor
		Member kabir = new Member("Kabir Malhotra");               // name-only constructor

		Member[] newMembers = {meena, rahulMember, anita, kabir};
		for (int i = 0; i < newMembers.length; i++) {
			System.out.println("Id " + newMembers[i].memberId + " | " + newMembers[i].memberName
					+ " | " + newMembers[i].city);
		}

		/* =====================================================================
		 * TASK 3
		 * Member 'Meena Trivedi' borrows the book with the MOST copies.
		 * The copy count changes through issueBook().
		 * ===================================================================== */
		System.out.println();
		System.out.println("===== TASK 3: MEENA BORROWS THE BOOK WITH MOST COPIES =====");

		// Find the book with the most copies
		Book mostCopies = shelf[0];
		for (int i = 1; i < shelf.length; i++) {
			if (shelf[i].copiesAvailable > mostCopies.copiesAvailable) {
				mostCopies = shelf[i];
			}
		}

		System.out.println("--- BEFORE ---");
		System.out.println("Book  : " + mostCopies.bookId + " | " + mostCopies.title + " | " + mostCopies.author
				+ " | Rs." + mostCopies.price + " | Copies: " + mostCopies.copiesAvailable);
		System.out.println("Member: " + meena.memberId + " | " + meena.memberName + " | " + meena.city
				+ " | Books issued: " + meena.booksIssued);

		if (mostCopies.issueBook()) {
			meena.booksIssued = meena.booksIssued + 1;
		}

		System.out.println("--- AFTER ---");
		System.out.println("Book  : " + mostCopies.bookId + " | " + mostCopies.title + " | " + mostCopies.author
				+ " | Rs." + mostCopies.price + " | Copies: " + mostCopies.copiesAvailable);
		System.out.println("Member: " + meena.memberId + " | " + meena.memberName + " | " + meena.city
				+ " | Books issued: " + meena.booksIssued);

		/* =====================================================================
		 * TASK 4
		 * Process 3 borrow requests written in the code. One request is for a
		 * book with a single copy that was already issued earlier in the run.
		 * ===================================================================== */

		System.out.println();
		System.out.println("===== TASK 4: BORROW REQUESTS =====");

		Member[] members = {meena, rahulMember};
		// Meena already borrowed one book in Task 3; start the count fresh here
		meena.booksIssued = 0;

		// Request r: member at index requestMember[r] wants book at index requestBook[r]
		//   Request 1: Meena -> "The Last Lantern Maker" (only 1 copy)  -> issued
		//   Request 2: Rahul -> "The Silent Monsoon"                    -> issued
		//   Request 3: Rahul -> "The Last Lantern Maker" (already gone) -> No copy available
		int[] requestMember = {0, 1, 1};
		int[] requestBook = {2, 0, 2};

		for (int r = 0; r < requestMember.length; r++) {
			Member m = members[requestMember[r]];
			Book b = shelf[requestBook[r]];

			System.out.println();
			System.out.println("Request " + (r + 1) + ": " + m.memberName + " wants '" + b.title + "'");

			if (b.issueBook()) {
				m.booksIssued = m.booksIssued + 1;
				System.out.println("Issued. Copies left: " + b.copiesAvailable
						+ " | " + m.memberName + " now has " + m.booksIssued + " book(s)");
			} else {
				System.out.println("No copy available");
			}
		}

		System.out.println();
		System.out.println("--- FINAL SHELF ---");
		for (int i = 0; i < shelf.length; i++) {
			System.out.println(shelf[i].bookId + " | " + shelf[i].title + " | " + shelf[i].author
					+ " | Rs." + shelf[i].price + " | Copies: " + shelf[i].copiesAvailable);
		}

		System.out.println("--- FINAL MEMBERS ---");
		for (int i = 0; i < members.length; i++) {
			System.out.println(members[i].memberId + " | " + members[i].memberName + " | " + members[i].city
					+ " | Books issued: " + members[i].booksIssued);
		}

		/* =====================================================================
		 * TASK 5 - Fines: calculateFine for 0, 5, 7 and 12 days late
		 * ===================================================================== */
		System.out.println();
		System.out.println("===== TASK 5: LATE FINES =====");

		int[] daysLate = {0, 5, 7, 12};
		for (int i = 0; i < daysLate.length; i++) {
			System.out.println(daysLate[i] + " days late: Rs." + b1.calculateFine(daysLate[i]));
		}

		/* =====================================================================
		 * TASK 6 - Static members, called through the class name
		 * ===================================================================== */
		System.out.println();
		System.out.println("===== " + Book.libraryName + " =====");
		System.out.println("Total copies on the shelf: " + Book.totalCopies(shelf));

		/* =====================================================================
		 * TASK 7 - Member.borrow(): same single-copy book borrowed twice
		 * (second fails), returned once, then borrowed a third time
		 * ===================================================================== */
		System.out.println();
		System.out.println("===== TASK 7: BORROW AND RETURN =====");

		Book singleCopy = new Book(107, "The Clockmaker's Daughter", "Tara Joshi", 300.0, 1);

		Member rahul = members[1];
		System.out.println("Rahul's books before: " + rahul.booksIssued);

		rahul.borrow(singleCopy);      // succeeds
		rahul.borrow(singleCopy);      // fails - no copy left
		singleCopy.returnBook();       // returned once
		rahul.borrow(singleCopy);      // succeeds again

		System.out.println("Rahul's books after: " + rahul.booksIssued);
		System.out.println("Copies left of '" + singleCopy.title + "': " + singleCopy.copiesAvailable);
		
		/* =====================================================================
		 * TASK 8 - Constructors: 5 books with the parameterized constructor
		 * and 1 with the default constructor
		 * ===================================================================== */
		
		System.out.println();
		System.out.println("===== TASK 8: CONSTRUCTORS =====");
		
		Book[] catalogue = new Book[6];
		catalogue[0] = new Book(201, "Monsoon Letters", "Pooja Nair", 340.0, 4);
		catalogue[1] = new Book(202, "The Salt Merchant", "Vikram Sethi", 410.0, 2);
		catalogue[2] = new Book(203, "Lanterns Over Kutch", "Hetal Patel", 275.0, 5);
		catalogue[3] = new Book(204, "Midnight at the Ghats", "Arjun Pillai", 520.0, 3);
		catalogue[4] = new Book(205, "Threads of Banaras", "Sana Qureshi", 190.0, 1);
		catalogue[5] = new Book();  
		
		for(int i=0;i<catalogue.length;i++) {
			System.out.println(catalogue[i].bookId + " | " + catalogue[i].title + " | " + catalogue[i].author
					+ " | Rs." + catalogue[i].price + " | Copies: " + catalogue[i].copiesAvailable);
		}
		
		/* =====================================================================
		 * TASK 9 - Copy constructor: second edition of the first book
		 * ===================================================================== */
		
		System.out.println();
		System.out.println("===== TASK 9: COPY CONSTRUCTOR =====");
		
		Book secondEditionBook = new Book(catalogue[0]);
		secondEditionBook.title = secondEditionBook.title + " - 2nd Edition";
		secondEditionBook.price = secondEditionBook.price+50;
		
		System.out.println("Original: " + catalogue[0].bookId + " | " + catalogue[0].title + " | "
				+ catalogue[0].author + " | Rs." + catalogue[0].price + " | Copies: " + catalogue[0].copiesAvailable);
		System.out.println("Copy    : " + secondEditionBook.bookId + " | " + secondEditionBook.title + " | "
				+ secondEditionBook.author + " | Rs." + secondEditionBook.price + " | Copies: " + secondEditionBook.copiesAvailable);
		
		/* =====================================================================
		 * TASK 10 - Overloaded issueBook(): one copy and several copies
		 * ===================================================================== */
		System.out.println();
		System.out.println("===== TASK 10: OVERLOADED issueBook =====");
		
		Book demo = new Book(301, "River of Stories", "Leela Menon", 360.0, 5);
		System.out.println("Copies at start: " + demo.copiesAvailable);
		
		System.out.println("issueBook()   -> " + demo.issueBook() + " | copies left: " + demo.copiesAvailable);
		System.out.println("issueBook(3)  -> " + demo.issueBook(3) + " | copies left: " + demo.copiesAvailable);
		System.out.println("issueBook(10) -> " + demo.issueBook(10) + " | copies left: " + demo.copiesAvailable);
		
		/* =====================================================================
		 * TASK 11 - Members created with both constructors (ids from nextId)
		 * ===================================================================== */
		System.out.println();
		System.out.println("===== TASK 11: MEMBER IDS 1001 TO 1004 =====");

		for (int i = 0; i < newMembers.length; i++) {
			System.out.println(newMembers[i].memberId + " | " + newMembers[i].memberName
					+ " | " + newMembers[i].city);
		}
 		
	}

}
