public class Show extends Attraction {

    private final String showTime;

    public Show(String id, String name, int capacityPerCycle, String showTime) {
        super(id, name, capacityPerCycle);
        if (showTime == null || showTime.trim().isEmpty()) {
            throw new IllegalArgumentException("Show time cannot be empty");
        }
        this.showTime = showTime;
    }

    public String getShowTime() {
        return showTime;
    }

    @Override
    public String getType() {
        return "Show";
    }

    @Override
    public String toString() {
        return super.toString() + " showTime=" + showTime;
    }
}
