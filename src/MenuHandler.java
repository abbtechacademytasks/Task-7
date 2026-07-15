import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuHandler {
    Library library = new Library();
    Scanner scanner = new Scanner(System.in);

    void run() {
        boolean exit = false;

        while (!exit) {
            System.out.println("Enter command: ADD, SHOW, SEARCH, CHECKOUT, RETURN, EXIT:");
            String command = scanner.nextLine().trim().toUpperCase();

            switch (command) {
                case "ADD":
                    callAddingMenu();
                    break;
                case "SHOW":
                    callShowMenu();
                    break;
                case "SEARCH":
                    callSearchMenu();
                    break;
                case "CHECKOUT":
                    callCheckoutMenu();
                    break;
                case "RETURN":
                    callReturnMenu();
                    break;
                case "EXIT":
                    System.out.println("Goodbye!");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid command, try again.");
            }
        }
    }

    private void callAddingMenu() {
        System.out.println("Enter what you want to add (BOOK/MAGAZINE):");
        String addingChoose = scanner.nextLine().trim().toUpperCase();

        switch (addingChoose) {
            case "BOOK":
                System.out.println("Enter title of book:");
                String bookTitle = scanner.nextLine();
                System.out.println("Enter bookAuthor of book:");
                String bookAuthor = scanner.nextLine();
                System.out.println("Enter how many pages in this book:");
                int bookPages = getIntegerFromUserInput(scanner.nextLine());

                if (bookPages == -1) {
                    break;
                }

                Book book = new Book(bookTitle, bookAuthor, bookPages);
                boolean libraryAddingResult = library.addItem(book);

                if (libraryAddingResult) {
                    System.out.println("Book added successfully!");
                    System.out.println(book.displayInfo());
                } else {
                    System.out.println("Book could not be added!");
                }
                break;
            case "MAGAZINE":
                System.out.println("Enter title of magazine:");
                String magazineTitle = scanner.nextLine();
                System.out.println("Enter the issue number of the magazine:");
                int magazineIssueNumber = getIntegerFromUserInput(scanner.nextLine());

                if (magazineIssueNumber == -1) {
                    break;
                }

                Magazine magazine = new Magazine(magazineTitle, magazineIssueNumber);
                boolean magazineAddingResult = library.addItem(magazine);

                if (magazineAddingResult) {
                   System.out.println("The magazine has been successfully added!");
                   System.out.println(magazine.displayInfo());
                }  else {
                    System.out.println("The magazine could not be added.");
                }
                break;
            default:
                System.out.println("Invalid choose.");
        }
    }

    private void callShowMenu() {
        List<Item> result = library.showAllItems();

        if (result.isEmpty()) {
            System.out.println("There are no items to show!");
            return;
        }

        for (Item item : result) {
            System.out.println(item.displayInfo());
        }
    }

    private void callSearchMenu() {
        System.out.println("Enter the searchedTitle of the item you want to search:");
        String searchedTitle = scanner.nextLine();
        ArrayList<Item> foundedItems = library.searchByTitle(searchedTitle);

        if (foundedItems.isEmpty()) {
            System.out.println("No items found!");
            return;
        }

        for (Item item : foundedItems) {
            System.out.println(item.displayInfo());
        }
    }

    private void callCheckoutMenu() {
        System.out.println("Enter the id of the item you want to check out:");
        boolean checkoutResult = library.checkoutItem(getIntegerFromUserInput(scanner.nextLine()));

        if (checkoutResult) {
            System.out.println("Item successfully checked out!");
        } else {
            System.out.println("Item not successfully checked out!");
        }
    }

    private void callReturnMenu() {
        System.out.println("Enter the id of the item you want to return to:");
        boolean returnResult = library.returnItem(getIntegerFromUserInput(scanner.nextLine()));

        if (returnResult) {
            System.out.println("Item successfully returned!");
        } else {
            System.out.println("Item not successfully returned!");
        }
    }

    private int getIntegerFromUserInput(String text) {
        int result = -1;
        try {
            result = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input!");
        }

        return result;
    }
}
