import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;

public abstract class Attraction {

    private final String id;
    private final String name;
    private final int capacityPerCycle;
    private Staff operator;
    private boolean closed;
    private int cyclesRun;
    private Park park;
    protected final LinkedList<Visitor> waitingLine;
    protected final ArrayList<Visitor> servedHistory;

    protected Attraction(String id, String name, int capacityPerCycle) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Attraction id cannot be empty");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Attraction name cannot be empty");
        }
        if (capacityPerCycle <= 0) {
            throw new IllegalArgumentException("Capacity per cycle must be positive: " + capacityPerCycle);
        }
        this.id = id;
        this.name = name;
        this.capacityPerCycle = capacityPerCycle;
        this.operator = null;
        this.closed = false;
        this.cyclesRun = 0;
        this.park = null;
        this.waitingLine = new LinkedList<>();
        this.servedHistory = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCapacityPerCycle() {
        return capacityPerCycle;
    }

    public Staff getOperator() {
        return operator;
    }

    public boolean hasOperator() {
        return operator != null;
    }

    public boolean isClosed() {
        return closed;
    }

    public void setClosed(boolean closed) {
        this.closed = closed;
    }

    public void setPark(Park park) {
        this.park = park;
    }

    public int getCyclesRun() {
        return cyclesRun;
    }

    public abstract String getType();

    public abstract void runCycle();

    public void assignOperator(Staff staff) {
        if (staff == null) {
            System.out.println("Cannot assign a null operator to " + name);
            return;
        }
        this.operator = staff;
        System.out.println("Operator " + staff.getName() + " assigned to " + name);
    }

    public void removeOperator() {
        if (operator == null) {
            System.out.println(name + " has no operator to remove");
            return;
        }
        System.out.println("Operator " + operator.getName() + " removed from " + name);
        this.operator = null;
    }

    // ==================== PART 3: WAITING LINE ====================

    public void addVisitorToLine(Visitor visitor) {
        if (visitor == null) {
            System.out.println(name + ": cannot add a null visitor to the line");
            return;
        }
        waitingLine.addLast(visitor);
        System.out.println(visitor.getName() + " joined the line at " + name
                + " (position " + waitingLine.size() + ")");
    }

    public Visitor removeNextVisitor() {
        if (waitingLine.isEmpty()) {
            System.out.println(name + " has nobody waiting in the line");
            return null;
        }
        Visitor next = waitingLine.removeFirst();
        System.out.println(next.getName() + " left the front of the line at " + name);
        return next;
    }

    public int getWaitingCount() {
        return waitingLine.size();
    }

    public void displayWaitingLine() {
        System.out.println("Waiting line at " + name + " (" + waitingLine.size() + " waiting):");
        if (waitingLine.isEmpty()) {
            System.out.println("  (empty)");
            return;
        }
        int position = 1;
        for (Visitor visitor : waitingLine) {
            System.out.println("  " + position + ". " + visitor);
            position++;
        }
    }

    // ==================== PART 4: VISIT HISTORY ====================

    public void recordServedVisitor(Visitor visitor) {
        if (visitor == null) {
            System.out.println(name + ": cannot record a null visitor");
            return;
        }
        servedHistory.add(visitor);
        System.out.println(name + " recorded " + visitor.getName()
                + " in its history (total " + servedHistory.size() + ")");
    }

    public boolean hasServed(Visitor visitor) {
        boolean found = servedHistory.contains(visitor);
        if (visitor == null) {
            System.out.println(name + " has not served a null visitor");
            return found;
        }
        System.out.println(name + (found ? " HAS served " : " has NOT served ")
                + visitor.getName() + " (id=" + visitor.getId() + ")");
        return found;
    }

    public int getServedCount() {
        return servedHistory.size();
    }

    public ArrayList<Visitor> getServedHistory() {
        return new ArrayList<>(servedHistory);
    }

    public LinkedList<Visitor> getWaitingLine() {
        return new LinkedList<>(waitingLine);
    }

    public void displayHistory() {
        System.out.println("History of " + name + " (" + servedHistory.size()
                + " records, in the order served):");
        if (servedHistory.isEmpty()) {
            System.out.println("  (empty)");
            return;
        }
        int number = 1;
        for (Visitor visitor : servedHistory) {
            System.out.println("  " + number + ". " + visitor);
            number++;
        }
    }

    public void displayHistorySortedByAge() {
        ArrayList<Visitor> sorted = new ArrayList<>(servedHistory);
        Collections.sort(sorted);
        System.out.println("History of " + name + " sorted by age (ascending):");
        for (Visitor visitor : sorted) {
            System.out.println("  " + visitor);
        }
    }

    public void displayHistorySortedByNameThenAge() {
        ArrayList<Visitor> sorted = new ArrayList<>(servedHistory);
        Collections.sort(sorted, new Comparator<Visitor>() {
            @Override
            public int compare(Visitor first, Visitor second) {
                int byName = first.getName().compareTo(second.getName());
                if (byName != 0) {
                    return byName;
                }
                return Integer.compare(first.getAge(), second.getAge());
            }
        });
        System.out.println("History of " + name + " sorted by name, then age:");
        for (Visitor visitor : sorted) {
            System.out.println("  " + visitor);
        }
    }

    // ==================== PART 5 & 8: SHARED CYCLE MACHINERY ====================

    protected int serveWaitingVisitors(int maximum) {
        int served = 0;
        while (served < maximum && !waitingLine.isEmpty()) {
            Visitor visitor = waitingLine.removeFirst();
            servedHistory.add(visitor);
            System.out.println("  " + name + " served " + visitor.getName()
                    + " (id=" + visitor.getId() + ")");
            served++;
        }
        if (park != null && served > 0) {
            park.recordVisitorsServed(served);
        }
        return served;
    }

    protected void recordCycle() {
        cyclesRun++;
        System.out.println("  " + name + " completed cycle number " + cyclesRun);
    }

    @Override
    public String toString() {
        String op = (operator == null) ? "none" : operator.getName();
        return String.format("%s[id=%s, name=%s, capacity=%d, operator=%s, closed=%s]",
                getType(), id, name, capacityPerCycle, op, closed);
    }
}
