package Basic;


	import java.util.Scanner;

	public class Main {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        Library library = new Library();

	        while (true) {
	            System.out.println("\n===== Library Management System =====");
	            System.out.println("1. Add Book");
	            System.out.println("2. Remove Book");
	            System.out.println("3. Search Book");
	            System.out.println("4. Display All Books");
	            System.out.println("5. Exit");
	            System.out.print("Enter your choice: ");

	            int choice;

	            // Input validation
	            try {
	                choice = Integer.parseInt(sc.nextLine());
	            } catch (NumberFormatException e) {
	                System.out.println("❌ Invalid input. Please enter a number.");
	                continue;
	            }

	            switch (choice) {
	                case 1:
	                    try {
	                        System.out.print("Enter Book ID: ");
	                        int id = Integer.parseInt(sc.nextLine());

	                        System.out.print("Enter Book Title: ");
	                        String title = sc.nextLine();

	                        System.out.print("Enter Author Name: ");
	                        String author = sc.nextLine();

	                        if (title.isEmpty() || author.isEmpty()) {
	                            System.out.println("❌ Fields cannot be empty.");
	                            break;
	                        }

	                        library.addBook(new Book(id, title, author));
	                    } catch (NumberFormatException e) {
	                        System.out.println("❌ Invalid ID format.");
	                    }
	                    break;

	                case 2:
	                    try {
	                        System.out.print("Enter Book ID to remove: ");
	                        int id = Integer.parseInt(sc.nextLine());
	                        library.removeBook(id);
	                    } catch (NumberFormatException e) {
	                        System.out.println("❌ Invalid ID.");
	                    }
	                    break;

	                case 3:
	                    System.out.print("Enter title or author to search: ");
	                    String keyword = sc.nextLine();
	                    library.searchBook(keyword);
	                    break;

	                case 4:
	                    library.displayBooks();
	                    break;

	                case 5:
	                    System.out.println("👋 Exiting... Thank you!");
	                    sc.close();
	                    return;

	                default:
	                    System.out.println("❌ Invalid choice. Try again.");
	            }
	        }
	    }
	}


