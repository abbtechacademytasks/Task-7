# Task-7

Task: Library Management System (with Menu)
1. Abstract class Item
   o Fields: title, id, isAvailable
   o Abstract method displayInfo()
   o Methods checkOut(), returnItem()
2. Subclasses Book (adds author, pages) and Magazine (adds issueNumber) — override
   displayInfo().
3. Class Library
   o Item[] items = new Item[10]; — plain array, manual index tracking (an int
   count field)
   o Methods: addItem(Item item), showAllItems(), checkOutItem(int id),
   returnItem(int id), searchByTitle(String keyword)
4. String methods — in searchByTitle(String keyword):
   o Use .toLowerCase(), .contains() or .equalsIgnoreCase(), and .trim() to
   make the search case-insensitive and whitespace-safe.
   o In addItem, use .length() to reject a blank/empty title (just skip with a printed
   message — no exceptions).

5. Switch-case on String — build a simple text menu in Main using a loop and switch on a
   String command (not int):
   Enter command: ADD, SHOW, SEARCH, CHECKOUT, RETURN, EXIT
   String command = scanner.nextLine().trim().toUpperCase();
   switch (command) {
   case &quot;ADD&quot;:
   // create Book or Magazine, call library.addItem()
   break;
   case &quot;SHOW&quot;:
   library.showAllItems();
   break;
   case &quot;SEARCH&quot;:
   // ask for keyword, call searchByTitle
   break;
   case &quot;CHECKOUT&quot;:
   // ask for id, call checkOutItem
   break;
   case &quot;RETURN&quot;:
   // ask for id, call returnItem
   break;
   case &quot;EXIT&quot;:
   System.out.println(&quot;Goodbye!&quot;);
   break;
   default:
   System.out.println(&quot;Invalid command, try again.&quot;);
   }