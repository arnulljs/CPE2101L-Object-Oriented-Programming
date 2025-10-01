public class Book{
	
	private String title;
	private String genre;
	private int pages;
	private static int maxPages = 0;
	private static String maxName = "";
	private static int bookCount = 0;
	private static int referenceCount = 0;
	private static int classicCount = 0;
	private static int religionCount = 0;
		
	public Book() {
		title="";
		genre="";
		pages=0;
		bookCount++;
		genreDefine();
		ifMaxPages();
	}
	
	public Book(String newTitle, String newGenre, int newPages) {
		title=newTitle;
		genre=newGenre;
		pages=newPages;
		bookCount++;
		genreDefine();
		ifMaxPages();
	}
	
	public void setTitle(String newTitle) {
		title=newTitle;
	}
	
	public void setGenre(String newGenre) {
		genre=newGenre;
	}
	
	public void setPages(int newPages) {
		pages=newPages;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getGenre() {
		return genre;
	}
	
	public int getPages() {
		return pages;
	}
	
	public void genreDefine() {
		String genreTest = genre.toUpperCase();
		switch(genreTest) {
			case "REFERENCE":
				referenceCount++;
				break;
			case "CLASSIC":
				classicCount++;
				break;
			case "RELIGION":
				religionCount++;
				break;
		}	
	}
	
	public static String ifMaxGenre() {
		int maxGenre = Math.max(referenceCount, Math.max(classicCount, religionCount));
		if (maxGenre == referenceCount) {
			return "Reference";
		}else if(maxGenre == classicCount){
			return "Classic";
		}else {
			return "Religion";
		}
	}
	
	public void ifMaxPages() {
		if(pages>maxPages) {
			maxName = title;
			maxPages = pages;
		}
	}
		
	public void bookDetails() {
		System.out.println(getTitle() + "\t\t\t" + getGenre() + "\t\t\t" + getPages());
	}
	
	public static String getMaxName() {
		return maxName;	
	}
	
	public static int getBookCount() {
		return bookCount;
	}	
}