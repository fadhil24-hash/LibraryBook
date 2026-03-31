import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Library lib = new Library();

        while (true){
        try{
            lib.addBook(new Book("Harry Potter", 5, Type.NOVEL));
            lib.addBook(new Book("Al-Kitab", 6, Type.BIBLE));
            lib.addBook(new Book("One punch Man", 0, Type.COMIC));

            lib.showBooks();

            System.out.println("Insert book name that want to be borrowed or type 'Exit': \n(Type 'Show Borrow' if you want to check)\n(Type 'return' if you want to return book)");
            String title = input.nextLine();

            if(title.equalsIgnoreCase("return")){
                System.out.println("Are you sure want to return? ('yes' if yes)\n(Type 'back' to come back)");
                lib.showBorrowedbooks();
                String returnBook = input.nextLine();
                if(returnBook.equalsIgnoreCase("back")){
                    System.out.println("OK");
                    continue;
                } else if (returnBook.equalsIgnoreCase("yes")) {
                    System.out.println("Insert which number you want to return: ");
                    int index = Integer.parseInt(input.nextLine());

                    lib.returnBook(index - 1);

                    System.out.println("return complete");
                    continue;
                }
            }

            if(title.equalsIgnoreCase("show borrow")){
             lib.showBorrowedbooks();
            }

            if (title.equalsIgnoreCase("exit")){
                System.out.println("Thank YOU!!!!!");
                break;
            }
            lib.borrowBook(title);

            lib.showBorrowedbooks();

        } catch (IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
        }catch (BookException e){
            System.out.println("Custom Error: "+e.getMessage());
        }catch (Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }}
}
