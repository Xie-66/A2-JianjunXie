import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class Park {

    private final String parkName;
    private final HashMap<String, Attraction> attractions;
    private final HashSet<Visitor> distinctVisitors;
    private final AtomicInteger totalVisitorsServed;

    public Park(String parkName) {
        if (parkName == null || parkName.trim().isEmpty()) {
            throw new IllegalArgumentException("Park name cannot be empty");
        }
        this.parkName = parkName;
        this.attractions = new HashMap<>();
        this.distinctVisitors = new HashSet<>();
        this.totalVisitorsServed = new AtomicInteger(0);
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
        attraction.setPark(this);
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

    // ==================== PART 8: PARK-WIDE COUNTER ====================

    public void recordVisitorsServed(int count) {
        if (count > 0) {
            totalVisitorsServed.addAndGet(count);
        }
    }

    public int getTotalVisitorsServed() {
        return totalVisitorsServed.get();
    }

    // ==================== PART 7: BACKUP ====================

    public boolean saveToFile(String fileName) {
        HashMap<Integer, Staff> staffMap = new HashMap<>();
        LinkedHashMap<Integer, Visitor> visitorMap = new LinkedHashMap<>();

        for (Attraction attraction : attractions.values()) {
            Staff operator = attraction.getOperator();
            if (operator != null) {
                staffMap.put(operator.getId(), operator);
            }
            for (Visitor visitor : attraction.getWaitingLine()) {
                visitorMap.put(visitor.getId(), visitor);
            }
            for (Visitor visitor : attraction.getServedHistory()) {
                visitorMap.put(visitor.getId(), visitor);
            }
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("PARK," + parkName);

            for (Staff staff : staffMap.values()) {
                writer.println("STAFF," + staff.getId() + "," + staff.getName() + ","
                        + staff.getAge() + "," + staff.getRole());
            }

            for (Visitor visitor : visitorMap.values()) {
                writer.println("VISITOR," + visitor.getId() + "," + visitor.getName() + ","
                        + visitor.getAge() + "," + visitor.getTicketType());
            }

            for (Attraction attraction : attractions.values()) {
                String extra;
                if (attraction instanceof Ride) {
                    extra = String.valueOf(((Ride) attraction).getMinHeight());
                } else if (attraction instanceof Show) {
                    extra = ((Show) attraction).getShowTime();
                } else {
                    extra = "";
                }
                String operatorId = (attraction.getOperator() == null)
                        ? "" : String.valueOf(attraction.getOperator().getId());
                writer.println("ATTRACTION," + attraction.getType() + "," + attraction.getId()
                        + "," + attraction.getName() + "," + attraction.getCapacityPerCycle()
                        + "," + extra + "," + operatorId);
            }

            for (Attraction attraction : attractions.values()) {
                for (Visitor visitor : attraction.getWaitingLine()) {
                    writer.println("WAITING," + attraction.getId() + "," + visitor.getId());
                }
            }

            for (Attraction attraction : attractions.values()) {
                for (Visitor visitor : attraction.getServedHistory()) {
                    writer.println("SERVED," + attraction.getId() + "," + visitor.getId());
                }
            }

            System.out.println("Backup written to " + fileName);
            return true;
        } catch (IOException e) {
            System.out.println("Backup failed: " + e.getMessage());
            return false;
        }
    }

    // ==================== PART 7: RESTORE ====================

    public static Park loadFromFile(String fileName) {
        ArrayList<String> lines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Restore failed: file not found -> " + fileName);
            return null;
        } catch (IOException e) {
            System.out.println("Restore failed: could not read " + fileName
                    + " (" + e.getMessage() + ")");
            return null;
        }

        Park park = null;
        HashMap<Integer, Staff> staffMap = new HashMap<>();
        HashMap<Integer, Visitor> visitorMap = new HashMap<>();
        HashMap<String, Attraction> loadedAttractions = new HashMap<>();
        int skipped = 0;

        // pass 1: park name, staff and visitors
        for (String line : lines) {
            String[] parts = line.split(",", -1);
            try {
                if (parts[0].equals("PARK")) {
                    if (parts.length != 2) {
                        throw new IllegalArgumentException("bad PARK line");
                    }
                    park = new Park(parts[1]);
                } else if (parts[0].equals("STAFF")) {
                    if (parts.length != 5) {
                        throw new IllegalArgumentException("bad STAFF line");
                    }
                    Staff staff = new Staff(Integer.parseInt(parts[1]), parts[2],
                            Integer.parseInt(parts[3]), parts[4]);
                    staffMap.put(staff.getId(), staff);
                } else if (parts[0].equals("VISITOR")) {
                    if (parts.length != 5) {
                        throw new IllegalArgumentException("bad VISITOR line");
                    }
                    Visitor visitor = new Visitor(Integer.parseInt(parts[1]), parts[2],
                            Integer.parseInt(parts[3]), parts[4]);
                    visitorMap.put(visitor.getId(), visitor);
                }
            } catch (RuntimeException e) {
                skipped++;
                System.out.println("Skipped bad line: " + line + " (" + e.getMessage() + ")");
            }
        }

        if (park == null) {
            System.out.println("Restore failed: no PARK header found in " + fileName);
            return null;
        }

        // pass 2: attractions
        for (String line : lines) {
            if (!line.startsWith("ATTRACTION,")) {
                continue;
            }
            String[] parts = line.split(",", -1);
            try {
                if (parts.length != 7) {
                    throw new IllegalArgumentException("bad ATTRACTION line");
                }
                Attraction attraction;
                if (parts[1].equals("Ride")) {
                    attraction = new Ride(parts[2], parts[3],
                            Integer.parseInt(parts[4]), Double.parseDouble(parts[5]));
                } else if (parts[1].equals("Show")) {
                    attraction = new Show(parts[2], parts[3],
                            Integer.parseInt(parts[4]), parts[5]);
                } else {
                    throw new IllegalArgumentException("unknown attraction type " + parts[1]);
                }
                if (!parts[6].isEmpty()) {
                    Staff operator = staffMap.get(Integer.parseInt(parts[6]));
                    if (operator == null) {
                        throw new IllegalArgumentException("unknown operator " + parts[6]);
                    }
                    attraction.assignOperator(operator);
                }
                loadedAttractions.put(attraction.getId(), attraction);
                park.registerAttraction(attraction);
            } catch (RuntimeException e) {
                skipped++;
                System.out.println("Skipped bad line: " + line + " (" + e.getMessage() + ")");
            }
        }

        // pass 3: waiting lines and histories
        for (String line : lines) {
            String[] parts = line.split(",", -1);
            if (!parts[0].equals("WAITING") && !parts[0].equals("SERVED")) {
                continue;
            }
            try {
                if (parts.length != 3) {
                    throw new IllegalArgumentException("bad " + parts[0] + " line");
                }
                Attraction attraction = loadedAttractions.get(parts[1]);
                Visitor visitor = visitorMap.get(Integer.parseInt(parts[2]));
                if (attraction == null) {
                    throw new IllegalArgumentException("unknown attraction " + parts[1]);
                }
                if (visitor == null) {
                    throw new IllegalArgumentException("unknown visitor " + parts[2]);
                }
                if (parts[0].equals("WAITING")) {
                    attraction.addVisitorToLine(visitor);
                } else {
                    attraction.recordServedVisitor(visitor);
                }
            } catch (RuntimeException e) {
                skipped++;
                System.out.println("Skipped bad line: " + line + " (" + e.getMessage() + ")");
            }
        }

        System.out.println("Restore finished from " + fileName
                + " with " + skipped + " bad line(s) skipped");
        return park;
    }
}
