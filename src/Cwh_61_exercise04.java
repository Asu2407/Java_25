
    class Library{

        String [] books;
        int no_of_book;
        Library(){
            this.books = new String[100];
            this.no_of_book = 0;

        }
        void addBook(String book){
            this.books[no_of_book] = book;
            no_of_book++;
            System.out.println( book + "has been added ");
        }
        void showAvailableBooks() {
            System.out.println("Available books are:");
            for (String book : this.books) {
                if (book == null){
                    continue;
                }
                    System.out.println("* " + books);
            }
        }
        void issueBook(String book){
          //  for (String b : this.books) // we cannot use for each loop as we have to put condition so we use for loop
            for(int i = 0; i< this.books.length;i++){

                if (this.books[i].equals(book)){
                    System.out.println("The book has been issued!");
                    this.books[i] = null;
                    return;
                }
                System.out.println("* " + book);
            }
            // we can also do it by array list but it is further topic
            System.out.println("this book doesn't exist ");
        }
        void returnBook(String book){
           addBook(book);
        }

    }
    public class Cwh_61_exercise04 {
   public static void main() {
       // You have to implement a library using java class Library
       //Method : issueBook  , returnBook ,showAvailableBooks, addBook
       // properties :Array to store the available books,
       // array to store the issued books
     // solved in 61
       Library centralLibrary = new Library();
       centralLibrary.addBook("C++");
       centralLibrary.addBook("THINK AND GROW RICH");
      centralLibrary.showAvailableBooks();
       centralLibrary.issueBook("C++");
       centralLibrary.showAvailableBooks();
       centralLibrary.returnBook("C++");
       centralLibrary.showAvailableBooks();
    }
}
