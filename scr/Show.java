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
    public void runCycle() {
        System.out.println(getName() + " is trying to run a cycle");
        if (!hasOperator()) {
            System.out.println("  refused: no operator is assigned");
            return;
        }
        if (waitingLine.isEmpty()) {
            System.out.println("  the house is empty, but the performance still goes ahead");
        }
        int served = serveWaitingVisitors(getCapacityPerCycle());
        System.out.println("  " + served + " visitor(s) admitted to the performance");
        recordCycle();
    }

    @Override
    public String toString() {
        return super.toString() + " showTime=" + showTime;
    }
}
