import java.util.Scanner;

public class Book{
    private final int id;
    private final String title;
    private final String author;
    private boolean issued; //start as false
    Book(int id, String title,String author){
       this.id = id;
       this.title=title;
       this.author=author;
       
    }
    int getId(){
        return id;
    }
  void issue(){
    if(issued){
     System.out.println("book is already issued");
  }
  else{
    issued = true;
    System.out.println("book is issued");
  }
}
   void returnBook(){
    if(!issued){
        System.out.println("book was not issued");
    }else{
        issued = false;
        System.out.println("book is returned thankyou!");
    }
   }
   @Override
   public String toString(){
      String status = issued ? "issued": "available";
      return title +" by "+author +" ( " + status +")";
   }
}
   

//   public static void main(String[] args) {

//     Scanner in = new Scanner(System.in);
//     while (true) {
//         System.out.println("1.add 2.list 3.issue 4.return 0.exit");
//         int choice = in.nextInt();
//         if(choice == 0) break;
//         switch (choice) {
//             case ->library.listBook();
                
                
//                 break;
        
//             default:
//                 break;
//         }
//     }
//     Library library = new Library();
//     library.addBook(new Book(23, "the boy", "gugr"));
//     library.addBook(new Book(36, "hiral", "hiya"));
//     library.listBooks();
//     //search by id
//     Book found = library.findById(23);
// if (found != null) {
//     found.issue();
//     System.out.println(found);
// } else {
//     System.out.println("book not found");
// }
//   }
// }