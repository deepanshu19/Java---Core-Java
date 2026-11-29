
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
	         * Keep 6 books (fictional titles, copies 1 to 5, price Rs.150 to Rs.600)
	         * in a Book[] array, print the shelf with a loop, then print the total
	         * value of the shelf (price x copies for every book).
	         * Hint: `new Book[6]` only creates six empty slots, so each object is
	         * created with `new Book()` before its fields are set.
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
	        
	        for(int i=0;i<shelf.length;i++)
	        {
	        	 System.out.println(shelf[i].bookId + " | " + shelf[i].title + " | " + shelf[i].author
	                     + " | Rs." + shelf[i].price + " | Copies: " + shelf[i].copiesAvailable);
	        	 
	        	 totalValue = totalValue + shelf[i].price * shelf[i].copiesAvailable;
	        }
	        
	        System.out.println("-------------------------");
	        System.out.println("Total value of the shelf: Rs." + totalValue);
	        
	        /* =====================================================================
	         * TASK 3
	         * Member 'Meena Trivedi' borrows the book with the MOST copies:
	         *   - reduce that book's copiesAvailable by 1
	         *   - raise her booksIssued by 1
	         *   - print both objects before and after
	         * ===================================================================== */
	        System.out.println();
	        System.out.println("===== TASK 3: MEENA BORROWS THE BOOK WITH MOST COPIES =====");
	        
	        Member meena = new Member();
	        meena.memberId = 1;
	        meena.memberName = "Meena Trivedi";
	        meena.city = "Ahmedabad";
	        meena.booksIssued = 0;
	        
	     // Find the book with the most copies
	        Book mostCopies = shelf[0];
	        for(int i=1;i<shelf.length;i++)
	        {
	        	if(shelf[i].copiesAvailable>mostCopies.copiesAvailable) {
	        		mostCopies = shelf[i];
	        	}
	        }
	        
	        System.out.println("--- BEFORE ---");
	        System.out.println("Book  : " + mostCopies.bookId + " | " + mostCopies.title + " | " + mostCopies.author
	                + " | Rs." + mostCopies.price + " | Copies: " + mostCopies.copiesAvailable);
	        System.out.println("Member: " + meena.memberId + " | " + meena.memberName + " | " + meena.city
	                + " | Books issued: " + meena.booksIssued);
	        
	        mostCopies.copiesAvailable = mostCopies.copiesAvailable - 1;
	        meena.booksIssued = meena.booksIssued+1;
	        
	        System.out.println("--- AFTER ---");
	        System.out.println("Book  : " + mostCopies.bookId + " | " + mostCopies.title + " | " + mostCopies.author
	                + " | Rs." + mostCopies.price + " | Copies: " + mostCopies.copiesAvailable);
	        System.out.println("Member: " + meena.memberId + " | " + meena.memberName + " | " + meena.city
	                + " | Books issued: " + meena.booksIssued);
	        
	        /* =====================================================================
	         * TASK 4
	         * Create 2 members in a Member[] and process 3 borrow requests written
	         * in the code. One request is for a book with a single copy that was
	         * already issued earlier in the run.
	         * ===================================================================== */
	        
	        System.out.println();
	        System.out.println("===== TASK 4: BORROW REQUESTS =====");
	        
	        Member[] members = new Member[2];
	        
	        members[0] = new Member();
	        members[0].memberId = 1;
	        members[0].memberName = "Meena Trivedi";
	        members[0].city = "Ahmedabad";
	        members[0].booksIssued = 0;
	        
	        members[1] = new Member();
	        members[1].memberId = 2;
	        members[1].memberName = "Rahul Shah";
	        members[1].city = "Surat";
	        members[1].booksIssued = 0;
	        
	     // Request r: member at index requestMember[r] wants book at index requestBook[r]
	        //   Request 1: Meena -> "The Last Lantern Maker" (only 1 copy)  -> issued
	        //   Request 2: Rahul -> "The Silent Monsoon"                    -> issued
	        //   Request 3: Rahul -> "The Last Lantern Maker" (already gone) -> No copy available
	        int[] requestMember = {0,1,1};
	        int[] requestBook = {2,0,2};
	        
	        for(int r=0;r<requestMember.length;r++)
	        {
	        	Member m = members[requestMember[r]];
	        	Book b =shelf[requestBook[r]];
	        	
	        	 System.out.println();
	             System.out.println("Request " + (r + 1) + ": " + m.memberName + " wants '" + b.title + "'");
	             
	             if (b.copiesAvailable == 0) {
	                 // No stock: print the message and change nothing
	                 System.out.println("No copy available");
	             } else {
	                 // Stock available: change the fields directly
	                 b.copiesAvailable = b.copiesAvailable - 1;
	                 m.booksIssued = m.booksIssued + 1;
	                 System.out.println("Issued. Copies left: " + b.copiesAvailable
	                         + " | " + m.memberName + " now has " + m.booksIssued + " book(s)");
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
	        
	}

}
