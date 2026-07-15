public class Magazine extends Item {
    private final int issueNumber;

    public Magazine(String title, int issueNumber) {
        super(title);
        this.issueNumber = issueNumber;
    }

    @Override
    String displayInfo() {
        return super.getId() + ". " + getTitle() + " (Issue number: " + issueNumber + "). Status: "
                + (super.isAvailable() ? "Available" : "Unavailable");
    }
}
