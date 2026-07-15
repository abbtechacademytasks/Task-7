import java.util.ArrayList;

public class Library {
    private final Item[] items = new Item[10];
    private int counter = 0;

    boolean addItem(Item item) {
        if (item == null) {
            return false;
        }

        if (counter == items.length) {
            return false;
        }

        if (item.getTitle().trim().length() == 0) { // isEmpty ilə eləmək daha cleandi
            return false;
        }

        item.setId(counter);
        items[counter] = item;
        counter++;

        return true;
    }

    ArrayList<Item> showAllItems() {
        ArrayList<Item> itemResultList = new ArrayList<>();

        for (Item item : items) {
            if (item != null) {
                itemResultList.add(item);
            }
        }

        return itemResultList;
    }

    boolean checkoutItem(int id) {
        if (id >= counter || id < 0) {
            return false;
        }

        if (items[id] == null) {
            return false;
        }

        if (!items[id].isAvailable()) {
            return false;
        }

        items[id].checkOut();
        return true;
    }

    boolean returnItem(int id) {
        if (id >= counter || id < 0) {
            return false;
        }

        if (items[id] == null) {
            return false;
        }

        if (items[id].isAvailable()) {
            return false;
        }

        items[id].returnItem();
        return true;
    }

    ArrayList<Item> searchByTitle(String keyword) {
        keyword = keyword.trim().toLowerCase();
        ArrayList<Item> resultItems = new ArrayList<>();

        for (Item item : items) {
            if (item == null) {
                continue;
            }

            if (item.getTitle().isBlank()) {
                continue;
            }

            if (item.getTitle().trim().toLowerCase().contains(keyword)) {
                resultItems.add(item);
            }
        }

        return resultItems;
    }
}
