public class Problem3{
public static void main(String[] args){
Book book1 = new Book("Introduction to Algorithms", "Cormen");
Book book2 =  new Book("Clear Code", "Robert Martin");
Professor prof1 = new Professor("Dr. Smith");
    Professor prof2 = new Professor("Dr. Johnson");
LibrarySystem library = new LibrarySystem();
library.checkout(prof1, book1);
    library.checkout(prof2, book2);
    library.checkout(prof2, book1);
    library.checkout(prof1, book2);
System.out.println("Professor objects: " + prof1.getName()+ ", " + prof2.getName());
System.out.println("Book objects: " + book1.getTitle()+ ", " + book2.getTitle());
}
}