package TP03_introOOP;


	public class MainApp {

	    public static void main(String[] args) {

	        // A. Create book1 via PARAMETERIZED constructor
	        Book book1 = new Book(
	            "Clean Code",
	            "Robert C. Martin",
	            3200.0,
	            2008,
	            464
	        );

	        // B. Create book2 via DEFAULT constructor + setters
	        Book book2 = new Book();

	        book2.setTitle("Effective Java");
	        book2.setAuthor("Joshua Bloch");
	        book2.setPrice(4500.0);
	        book2.setYear(2018);
	        book2.setPages(416);

	        // C. Display both
	        System.out.println("=== Book 1 ===");
	        book1.displayInfo();

	        System.out.println("=== Book 2 ===");
	        book2.displayInfo();

	        // D. Test validation
	        System.out.println("\n=== Testing validation ===");

	        book1.setPrice(-500.0);
	        book1.setYear(1200);
	        book1.setTitle("");
	        book1.setAuthor(null);
	        book1.setPages(-10);

	        // E. Valid changes
	        book1.setPrice(2900.0);
	        book1.setPages(500);

	        System.out.println("\n=== Book 1 after valid updates ===");
	        book1.displayInfo();

	        // F. isRecent behavior
	        System.out.println("Is Book 1 recent? " + book1.isRecent());
	        System.out.println("Is Book 2 recent? " + book2.isRecent());

	        // G. Copy constructor
	        Book book3 = new Book(book1);
	        book3.setTitle("Clean Code (2nd Edition)");

	        System.out.println("\n=== Book 3 (Copy of Book 1) ===");
	        book3.displayInfo();

	        // H. Static counter
	        System.out.println("Total books created: " + Book.getBookCount());
	     // Create Book 4 - Task 2
	        Book Book4 = new Book("rich dad ikhlas", "robrt kasmi", 100, 2018, 208);

	        System.out.println("\n=== Book 4 after valid price update ===");
	        Book4.displayInfo();
	     // Task 03: Full Validation Test

	     // Test invalid values
	     Book4.setPages(-5);
	     Book4.displayInfo();

	     Book4.setPages(0);
	     Book4.displayInfo();

	     Book4.setYear(2035);
	     Book4.displayInfo();

	     // Test valid values
	     Book4.setPages(350);
	     Book4.displayInfo();

	     Book4.setYear(2010);
	     Book4.displayInfo();

	  // Task 4: Test isLongBook()

	     System.out.println("Is Book 1 long? " + book1.isLongBook());

	     System.out.println("Is Book 2 long? " + book2.isLongBook());

	     System.out.println("Is Book 3 long? " + book3.isLongBook());

	     System.out.println("Is Book 4 long? " + Book4.isLongBook());


	    }
	}