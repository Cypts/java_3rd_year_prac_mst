import java.util.*;
class Books{
    int bookid;
    int tileid;
    boolean available;
    Books(int id, int title, boolean available){
        this.bookid=id;
        this.tileid=title;
        this.available=available;
    }   
}
class rent extends Books{
    rent(int id, int title, boolean available){
        super(id, title, available);
    }
    public void rentBook() {
        if(available){
            available=false;
            System.out.println("Book rented successfully");   
        }
        else{
            System.out.println("Already checked out");
        }
    }
}
class returnBook extends Books{
    returnBook(int id, int title, boolean available){
        super(id, title, available);
    }
    public void returnBook() {
        if(!available){
            available=true;
            System.out.println("Book returned successfully");
        }
        else{
            System.out.println("Already available");
        }
    }
}
class display extends Books{
    display(int id, int title, boolean available){
        super(id, title, available);
    }
    public void displayDetails() {
        String status = "false";
        if(available){
            status = "true";
        }
        System.out.println("Book ID: " + bookid);
        System.out.println("Title Code: " + tileid);
        System.out.println("Available: " + status);
    }
}
public class test {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        int tileid = sc.nextInt();   
        boolean available = true;
        while (true) {
            System.out.println("Menu:");
            System.out.println("1. Rent a Book");
            System.out.println("2. Return a Book");
            System.out.println("3. Display Details");
            System.out.println("4. Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    rent r = new rent(id, tileid, available);
                    r.rentBook();
                    available = r.available;
                    break;
                case 2:
                    returnBook rb = new returnBook(id, tileid, available);
                    rb.returnBook();
                    available = rb.available;
                    break;
                case 3:
                    display d = new display(id, tileid, available);
                    d.displayDetails();
                    break;
                case 4:
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
        }

    }
}