import java.util.HashMap;
import java.util.HashSet;

public class Park {

    private final String parkName;
    private final HashMap<String, Attraction> attractions;
    private final HashSet<Visitor> distinctVisitors;

    public Park(String parkName) {
        if (parkName == null || parkName.trim().isEmpty()) {
            throw new IllegalArgumentException("Park name cannot be empty");
        }
        this.parkName = parkName;
        this.attractions = new HashMap<>();
        this.distinctVisitors = new HashSet<>();
    }

    public String getParkName() {
        return parkName;
    }

    public int getAttractionCount() {
        return attractions.size();
    }

    public void registerAttraction(Attraction attraction) {
        if (attraction == null) {
            System.out.println("Cannot register a null attraction");
            return;
        }
        if (attractions.containsKey(attraction.getId())) {
            System.out.println("An attraction with id " + attraction.getId()
                    + " is already registered");
            return;
        }
        attractions.put(attraction.getId(), attraction);
        System.out.println("Registered " + attraction.getType() + " "
                + attraction.getName() + " (id=" + attraction.getId() + ") in " + parkName);
    }

    public Attraction findAttraction(String id) {
        if (id == null || id.trim().isEmpty()) {
            System.out.println("Invalid attraction id");
            return null;
        }
        Attraction found = attractions.get(id);
        if (found == null) {
            System.out.println("No attraction registered with id " + id);
        } else {
            System.out.println("Looked up id " + id + " -> " + found);
        }
        return found;
    }

    public void reportSeatCounts() {
        System.out.println("Seat counts in " + parkName + ":");
        if (attractions.isEmpty()) {
            System.out.println("  (no attractions registered)");
            return;
        }
        for (Attraction attraction : attractions.values()) {
            System.out.println("  " + attraction.getId() + " " + attraction.getName()
                    + " (" + attraction.getType() + "): "
                    + attraction.getServedCount() + " seats served");
        }
    }

    public int countDistinctVisitors() {
        distinctVisitors.clear();
        for (Attraction attraction : attractions.values()) {
            distinctVisitors.addAll(attraction.getServedHistory());
        }
        return distinctVisitors.size();
    }

    public void reportDistinctVisitors() {
        int total = countDistinctVisitors();
        System.out.println("Distinct visitors admitted across " + parkName + ": " + total);
        if (total == 0) {
            System.out.println("  (nobody has been served yet)");
            return;
        }
        for (Visitor visitor : distinctVisitors) {
            System.out.println("  " + visitor);
        }
    }
}
