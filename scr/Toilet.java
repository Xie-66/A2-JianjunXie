public class Toilet implements Inspectable {

    private final String id;
    private final String name;
    private final int stalls;
    private boolean closed;
    private boolean inspectionInProgress;
    private String lastInspectionResult;

    public Toilet(String id, String name, int stalls) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Toilet id cannot be empty");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Toilet name cannot be empty");
        }
        if (stalls <= 0) {
            throw new IllegalArgumentException("Stall count must be positive: " + stalls);
        }
        this.id = id;
        this.name = name;
        this.stalls = stalls;
        this.closed = false;
        this.inspectionInProgress = false;
        this.lastInspectionResult = "NOT INSPECTED";
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isClosed() {
        return closed;
    }

    @Override
    public String getInspectionLabel() {
        return "Toilet " + name + " (" + id + ")";
    }

    @Override
    public void beginInspection() {
        inspectionInProgress = true;
        closed = true;
        System.out.println(getInspectionLabel() + " is now CLOSED for inspection");
    }

    @Override
    public void recordInspectionResult(boolean passed) {
        inspectionInProgress = false;
        if (passed) {
            lastInspectionResult = "PASSED";
            closed = false;
            System.out.println(getInspectionLabel() + " passed inspection and is reopened");
        } else {
            lastInspectionResult = "FAILED";
            closed = true;
            System.out.println(getInspectionLabel() + " FAILED inspection and stays CLOSED");
        }
    }

    @Override
    public String getInspectionStatus() {
        if (inspectionInProgress) {
            return "INSPECTION IN PROGRESS (closed)";
        }
        if (closed) {
            return "CLOSED - last result: " + lastInspectionResult;
        }
        return "OPEN - last result: " + lastInspectionResult;
    }

    @Override
    public String toString() {
        return String.format("Toilet[id=%s, name=%s, stalls=%d, closed=%s]",
                id, name, stalls, closed);
    }
}
