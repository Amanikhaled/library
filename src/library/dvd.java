package library;

public class dvd extends libraryItem {

    private final int duration;

    public dvd(int catalogueId, String title, int duration) {

        super(catalogueId, title, "DVD", 1.00);

        if (duration <= 0) {
            throw new IllegalArgumentException("Duration must be greater than 0.");
        }
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public String getExtraDetail() {
        return "Duration: " + duration + " minutes";
    }
}
