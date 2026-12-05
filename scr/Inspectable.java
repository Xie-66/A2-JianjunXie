public interface Inspectable {

    String getInspectionLabel();

    void beginInspection();

    void recordInspectionResult(boolean passed);

    String getInspectionStatus();
}
