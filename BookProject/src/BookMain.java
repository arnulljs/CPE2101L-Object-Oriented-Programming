public class BookMain{
	
	private static Book bookOne;
	private static Book bookTwo;
	private static Book bookThree;
	private static Book bookFour;
	
	
	public static void setBooks() {
		bookOne = new Book("Charlotte's Web", "Classic", 150);
		bookTwo = new Book("Holy Bible", "Religion", 1000);
		bookThree = new Book("Bible History", "Religion", 300);
		bookFour = new Book("My First Atlas", "Reference", 200);
	}
		
	public static void main(String[] args) {
		
		System.out.println("Title				Genre				No. of Pages");
		System.out.println("=======================================================================================");
		setBooks();
		bookOne.bookDetails();
		bookTwo.bookDetails();
		bookThree.bookDetails();
		bookFour.bookDetails();
		
		System.out.println("\n\n\"" + Book.getMaxName() + "\" holds the highest number of pages.");
		System.out.println("The book that has the most genre is \"" + Book.ifMaxGenre() + "\"");
		System.out.print("There are a total of " + Book.getBookCount() + " books in the library.");
		
	}
}