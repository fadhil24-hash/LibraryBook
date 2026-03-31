import java.util.ArrayList;
import java.util.HashSet;

public class Library {
    private HashSet<Book> books = new HashSet<>();
    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    public void addBook (Book book){
        books.add(book);
    }

    public void returnBook (int index) throws BookException{
        if(borrowedBooks.isEmpty()){
            throw new BookException("Nothing to return");
        }

        if(index < 0||index>=borrowedBooks.size()){
            throw new BookException("Pilih yang mana sih");
        }

        Book book = borrowedBooks.get(index);

        book.setStock(book.getStock()+1);

        borrowedBooks.remove(index);}

    public void showBooks() {
        System.out.println("\n=== Book List ===");
        int i = 1;
        for (Book b : books) {
            System.out.println(i++ + ". " + b.getTitle() +
                    " (" + b.getType() + ") - Stock: " + b.getStock());
        }
    }
    public void borrowBook(String title) throws BookException{
        if (title == null || title.isEmpty()){
            throw new BookException("Title shouldn't be empty");
        }

        for (Book book : books){
            if (book.getTitle().equalsIgnoreCase(title)){
                if(book.getStock()==0){
                    throw new BookException("Stock is empty");
                }
                book.setStock(book.getStock()-1);
                book.setBookStatus(BookStatus.BORROWED);
                borrowedBooks.add(book);

                System.out.println("Borrowing complete");
                return;
            }
        }

        throw new BookException("Book couldn't be found!");
    }

    public void showBorrowedbooks(){
        if(borrowedBooks.isEmpty()){
            System.out.println("Nothing is borrowed");
        }
        for (int i = 0; i<borrowedBooks.size();i++){
            System.out.println((i+1)+". "+borrowedBooks.get(i).getTitle());
        }
    }
}
