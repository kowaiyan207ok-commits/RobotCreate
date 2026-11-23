package miniproject_Day2;

public class Book {
	String id;
	String title;
	String author;
	boolean isAvailable=false;
	public String getId() {
		return id;
	}
	
	public Book(String id, String title, String author) {
		
		this.id = id;
		this.title = title;
		this.author = author;
	}

	public void setId(String id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public void setIsAvailable(boolean av) {
		this.isAvailable = av;
	}
	
	
	@Override
	public String toString() {
		return "Book [id=" + id + ", title=" + title + ", author=" + author + ", isAvailable=" +(isAvailable?"Yes":"No")+ "]";
	}
	
	
	

}
