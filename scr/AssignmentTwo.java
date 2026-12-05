import java.util.ArrayList;
import java.util.Collections;

public class AssignmentTwo {

    public static void main(String[] args) {

        // ==================== PART 1: PEOPLE ====================
        System.out.println("===== PART 1: PEOPLE =====");

        Staff s1 = new Staff(101, "Alice Chen", 28, "Ride Operator");
        Staff s2 = new Staff(102, "Ben Torres", 35, "Ticketing Officer");
        Staff s3 = new Staff(103, "Carla Diaz", 41);

        Visitor v1 = new Visitor(201, "Daniel Kim", 24, "STANDARD");
        Visitor v2 = new Visitor(202, "Emma Wilson", 9, "CHILD");
        Visitor v3 = new Visitor(203, "Frank Muller", 57, "SENIOR");
        Visitor v4 = new Visitor(204, "Grace Lee", 31);

        System.out.println("-- Staff --");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

        System.out.println("-- Visitors (original order) --");
        System.out.println(v1);
        System.out.println(v2);
        System.out.println(v3);
        System.out.println(v4);

        ArrayList<Visitor> visitors = new ArrayList<>();
        visitors.add(v1);
        visitors.add(v2);
        visitors.add(v3);
        visitors.add(v4);

        Collections.sort(visitors);
        System.out.println("-- Visitors sorted by age (ascending) --");
        for (Visitor v : visitors) {
            System.out.println(v);
        }

        Visitor v1Copy = new Visitor(201, "Someone Else", 99, "VIP");
        System.out.println("-- equals / hashCode check --");
        System.out.println("v1 equals v1Copy      : " + v1.equals(v1Copy));
        System.out.println("v1 equals v2          : " + v1.equals(v2));
        System.out.println("v1 hashCode == v1Copy : " + (v1.hashCode() == v1Copy.hashCode()));

        System.out.println("-- validation check --");
        try {
            Visitor bad = new Visitor(-5, "", 200, "STANDARD");
            System.out.println(bad);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected as expected: " + e.getMessage());
        }

        System.out.println("END OF PART 1");
    }
}
