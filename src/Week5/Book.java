package Week5;
public class Book {
    String title;
    String author;
    int year;
    // Constructor
    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }
    public int add(int a,int b) {
    	
    	return a+b;
    }
    // Override toString()
//    @Override
//    public String toString() {
//        return "Book{title='" + title
//                + "', author='" + author
//                + "', year=" + year + "}";
//   =
   
    public static void main(String[] args) {

        Book book = new Book(
                "The Great Gatsby",
                "F. Scott Fitzgerald",
                1925
        );
        int result=book.add(2,3);
        System.out.println(result);
        System.out.println(book);
    }
}





