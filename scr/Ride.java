public class Ride extends Attraction implements Inspectable {

    private final double minHeight;
    private boolean inspectionInProgress;
    private String lastInspectionResult;

    public Ride(String id, String name, int capacityPerCycle, double minHeight) {
        super(id, name, capacityPerCycle);
        if (minHeight < 0) {
            throw new IllegalArgumentException("Minimum height cannot be negative: " + minHeight);
        }
        this.minHeight = minHeight;
        this.inspectionInProgress = false;
        this.lastInspectionResult = "NOT INSPECTED";
    }

    public double getMinHeight() {
        return minHeight;
    }

    @Override
    public String getType() {
        return "Ride";
    }

    @Override
    public void runCycle() {
        System.out.println(getName() + " is trying to run a cycle");
        if (!hasOperator()) {
            System.out.println("  refused: no operator is assigned");
            return;
        }
        if (isClosed()) {
            System.out.println("  refused: the ride is closed for inspection");
            return;
        }
        if (waitingLine.isEmpty()) {
            System.out.println("  refused: nobody is waiting in the line");
            return;
        }
        int served = serveWaitingVisitors(getCapacityPerCycle());
        System.out.println("  " + served + " visitor(s) dispatched");
        recordCycle();
    }

    @Override
    public String getInspectionLabel() {
        return "Ride " + getName() + " (" + getId() + ")";
    }

    @Override
    public void beginInspection() {
        inspectionInProgress = true;
        setClosed(true);
        System.out.println(getInspectionLabel() + " is now CLOSED for inspection");
    }

    @Override
    public void recordInspectionResult(boolean passed) {
        inspectionInProgress = false;
        if (passed) {
            lastInspectionResult = "PASSED";
            setClosed(false);
            System.out.println(getInspectionLabel() + " passed inspection and is reopened");
        } else {
            lastInspectionResult = "FAILED";
            setClosed(true);
            System.out.println(getInspectionLabel() + " FAILED inspection and stays CLOSED");
        }
    }

    @Override
    public String getInspectionStatus() {
        if (inspectionInProgress) {
            return "INSPECTION IN PROGRESS (closed)";
        }
        if (isClosed()) {
            return "CLOSED - last result: " + lastInspectionResult;
        }
        return "OPEN - last result: " + lastInspectionResult;
    }

    @Override
    public String toString() {
        return super.toString() + " minHeight=" + minHeight + "m";
    }
}
