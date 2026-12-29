import java.util.ArrayList;
import java.util.Scanner;

public class Library {
  private final ArrayList<Book> books = new ArrayList<>();

  void addBook(Book book){
    books.add(book);
  }
  void listBooks(){
    if(books.isEmpty()){
      System.out.println("no books yet");
    }
    for(Book book:books){
      System.out.println(book);
    }
  }
  Book findById(int id){
    for(Book book:books){
      if(book.getId() == id){
        return book;
      }
    }
    return null;
  }

   static int readNumber(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("please enter a number");
            }
        }
    }

  public static void main (String [] args){
    Scanner in = new Scanner(System.in);
    Library library = new Library();
    while(true){
      System.out.println("1.add 2.list 3.issue 4.return 5.exit");int choice = readNumber (in,"choice:");
      if(choice ==5) break;
      switch (choice) {
         case 1 -> {
                    int id = readNumber(in, "id: ");
                    if (library.findById(id) != null) {
                        System.out.println("this id is already used");
                    } else {
                        System.out.print("title: ");
                        String title = in.nextLine();
                        System.out.print("author: ");
                        String author = in.nextLine();
                        library.addBook(new Book(id, title, author));
                        System.out.println("book added");
                    }
                }
                case 2 -> library.listBooks();
                case 3, 4 -> {
                    Book book = library.findById(readNumber(in, "id: "));
                    if (book == null) {
                        System.out.println("book not found");
                    } else if (choice == 3) {
                        book.issue();
                    } else {
                        book.returnBook();
                    }
                }
        
      
        default->System.out.println("unkonw choice");
         
      }
    }
  }
}
