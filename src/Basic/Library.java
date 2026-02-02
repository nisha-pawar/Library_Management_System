package Basic;


	import java.io.*;
	import java.util.ArrayList;
	import java.util.Scanner;

	public class Library {

	    private ArrayList<Book> books;
	    private final String FILE_NAME = "books.dat";

	    public Library() {
	        books = loadBooks();
	    }

	    // Add book
	    public void addBook(Book book) {
	        books.add(book);
	        saveBooks();
	        System.out.println("✅ Book added successfully.");
	    }

	    // Remove book by ID
	    public void removeBook(int id) {
	        boolean found = false;

	        for (Book book : books) {
	            if (book.getId() == id) {
	                books.remove(book);
	                saveBooks();
	                System.out.println("✅ Book removed successfully.");
	                found = true;
	                break;
	            }
	        }

	        if (!found) {
	            System.out.println("❌ Book not found.");
	        }
	    }

	    // Search book
	    public void searchBook(String keyword) {
	        boolean found = false;

	        for (Book book : books) {
	            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
	                book.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
	                System.out.println(book);
	                found = true;
	            }
	        }

	        if (!found) {
	            System.out.println("❌ No matching books found.");
	        }
	    }

	    // Display all books
	    public void displayBooks() {
	        if (books.isEmpty()) {
	            System.out.println("📂 Library is empty.");
	            return;
	        }

	        System.out.println("\n📚 Available Books:");
	        for (Book book : books) {
	            System.out.println(book);
	        }
	    }

	    // Save books to file
	    private void saveBooks() {
	        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
	            oos.writeObject(books);
	        } catch (IOException e) {
	            System.out.println("⚠ Error saving data.");
	        }
	    }

	    // Load books from file
	    @SuppressWarnings("unchecked")
	    private ArrayList<Book> loadBooks() {
	        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
	            return (ArrayList<Book>) ois.readObject();
	        } catch (Exception e) {
	            return new ArrayList<>();
	        }
	    }
	}


