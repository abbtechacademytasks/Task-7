public abstract class Item {
    private int id;
    private String title;
    private boolean isAvailable;

    public Item(String title) {
        this.title = title;
        this.isAvailable = true;
    }

    abstract String displayInfo();

    void checkOut() {
        isAvailable = false;
    }

    void returnItem() {
        isAvailable = true;
    }

    int getId() {
        return id;
    }

    void setId(int id) {
        this.id = id;
    }

    String getTitle() {
        return title;
    }

    boolean isAvailable() {
        return isAvailable;
    }
}
