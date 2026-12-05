import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;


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

        // ==================== PART 2: ATTRACTIONS ====================
        System.out.println("\n===== PART 2: ATTRACTIONS =====");

        Ride coaster = new Ride("R01", "Thunder Coaster", 4, 1.40);
        Show dolphinShow = new Show("S01", "Dolphin Show", 1, "10:30");
        Toilet centralToilet = new Toilet("T01", "Central Restroom", 6);

        System.out.println("-- Created attractions and a facility --");
        System.out.println(coaster);
        System.out.println(dolphinShow);
        System.out.println(centralToilet);

        System.out.println("-- Operator assignment --");
        coaster.assignOperator(s1);
        dolphinShow.assignOperator(s2);
        coaster.removeOperator();
        coaster.assignOperator(s1);
        dolphinShow.assignOperator(s3);

        System.out.println("-- Inspections --");
        s2.performInspection(coaster);
        s2.performInspection(centralToilet);

        System.out.println("-- State after inspection --");
        System.out.println(coaster);
        System.out.println(centralToilet);

        System.out.println("END OF PART 2");
        
        // ==================== PART 3: WAITING LINE ====================
        System.out.println("\n===== PART 3: WAITING LINE =====");

        coaster.addVisitorToLine(v1);
        coaster.addVisitorToLine(v2);
        coaster.addVisitorToLine(v3);
        coaster.addVisitorToLine(v4);

        coaster.displayWaitingLine();

        Visitor servedOne = coaster.removeNextVisitor();
        System.out.println("Served next: " + servedOne);

        coaster.displayWaitingLine();

        System.out.println("-- Trying to remove from an empty line --");
        Ride smallRide = new Ride("R02", "Tea Cups", 3, 1.10);
        smallRide.removeNextVisitor();

        System.out.println("END OF PART 3");

        // ==================== PART 4: VISIT HISTORY ====================
        System.out.println("\n===== PART 4: VISIT HISTORY =====");

        coaster.recordServedVisitor(servedOne);
        coaster.recordServedVisitor(v3);
        coaster.recordServedVisitor(v4);
        coaster.recordServedVisitor(v2);

        coaster.displayHistory();

        System.out.println("-- Membership checks --");
        coaster.hasServed(v1);
        coaster.hasServed(v3);

        System.out.println("Total visitors served by " + coaster.getName()
                + ": " + coaster.getServedCount());

        coaster.displayHistorySortedByAge();
        coaster.displayHistorySortedByNameThenAge();

        System.out.println("END OF PART 4");
        
        // ==================== PART 5: OPERATING AN ATTRACTION ====================
        System.out.println("\n===== PART 5: OPERATING AN ATTRACTION =====");

        Ride ferrisWheel = new Ride("R03", "Ferris Wheel", 2, 1.20);
        Show magicShow = new Show("S02", "Magic Show", 3, "14:00");

        ferrisWheel.assignOperator(s1);
        magicShow.assignOperator(s3);

        ferrisWheel.addVisitorToLine(v1);
        ferrisWheel.addVisitorToLine(v2);
        ferrisWheel.addVisitorToLine(v3);
        ferrisWheel.addVisitorToLine(v4);
        magicShow.addVisitorToLine(v1);
        magicShow.addVisitorToLine(v2);

        System.out.println("-- Before running any cycle --");
        ferrisWheel.displayWaitingLine();
        System.out.println("Cycles run by " + ferrisWheel.getName() + ": " + ferrisWheel.getCyclesRun());
        System.out.println("Cycles run by " + magicShow.getName() + ": " + magicShow.getCyclesRun());

        System.out.println("-- Ride cycles (capacity 2 per cycle) --");
        ferrisWheel.runCycle();
        ferrisWheel.runCycle();
        ferrisWheel.runCycle();

        System.out.println("-- Show cycles (capacity 3 per cycle) --");
        magicShow.runCycle();
        magicShow.runCycle();

        System.out.println("-- Ride refuses while closed for inspection --");
        ferrisWheel.addVisitorToLine(v2);
        ferrisWheel.beginInspection();
        ferrisWheel.runCycle();
        ferrisWheel.recordInspectionResult(true);

        System.out.println("-- Show refuses without an operator --");
        magicShow.removeOperator();
        magicShow.runCycle();

        System.out.println("-- After running --");
        ferrisWheel.displayWaitingLine();
        ferrisWheel.displayHistory();
        magicShow.displayWaitingLine();
        magicShow.displayHistory();
        System.out.println("Cycles run by " + ferrisWheel.getName() + ": " + ferrisWheel.getCyclesRun());
        System.out.println("Cycles run by " + magicShow.getName() + ": " + magicShow.getCyclesRun());

        System.out.println("END OF PART 5");
        
        // ==================== PART 6: MANAGING THE PARK ====================
        System.out.println("\n===== PART 6: MANAGING THE PARK =====");

        Park park = new Park("Sunshine Theme Park");

        park.registerAttraction(coaster);
        park.registerAttraction(ferrisWheel);
        park.registerAttraction(magicShow);
        park.registerAttraction(dolphinShow);

        System.out.println("-- Duplicate registration is refused --");
        park.registerAttraction(coaster);

        System.out.println("-- Lookup by identifier --");
        park.findAttraction("R01");
        park.findAttraction("S02");
        park.findAttraction("R99");

        System.out.println("-- Seat counts per attraction --");
        park.reportSeatCounts();

        System.out.println("-- Distinct visitors across the park --");
        park.reportDistinctVisitors();

        System.out.println("END OF PART 6");
        
        // ==================== PART 7: BACKING UP AND RESTORING ====================
        System.out.println("\n===== PART 7: BACKING UP AND RESTORING =====");

        String backupFile = "park-backup.txt";

        System.out.println("-- Saving the park --");
        park.saveToFile(backupFile);

        System.out.println("-- Restoring into a fresh park --");
        Park restored = Park.loadFromFile(backupFile);
        if (restored != null) {
            restored.reportSeatCounts();
            Attraction restoredCoaster = restored.findAttraction("R01");
            if (restoredCoaster != null) {
                restoredCoaster.displayWaitingLine();
                restoredCoaster.displayHistory();
                System.out.println("Cycles run recorded for "
                        + restoredCoaster.getName() + ": "
                        + restoredCoaster.getCyclesRun());
            }
        }

        System.out.println("-- Restoring from a missing file --");
        Park.loadFromFile("no-such-file.txt");

        System.out.println("-- Restoring from a corrupted file --");
        try (PrintWriter corrupt = new PrintWriter(new FileWriter("corrupted-backup.txt"))) {
            corrupt.println("PARK,Broken Park");
            corrupt.println("STAFF,101,Alice Chen,28,Ride Operator");
            corrupt.println("VISITOR,301,Broken Line,abc,STANDARD");
            corrupt.println("VISITOR,302,Good Visitor,40,STANDARD");
            corrupt.println("ATTRACTION,Ride,R90,Surviving Ride,2,1.20,101");
            corrupt.println("ATTRACTION,Train,X01,Bad Type,2,0,101");
            corrupt.println("SERVED,R90,302");
            corrupt.println("SERVED,R90,999");
            corrupt.println("this line is complete garbage");
        } catch (IOException e) {
            System.out.println("Could not create the test file: " + e.getMessage());
        }

        Park recovered = Park.loadFromFile("corrupted-backup.txt");
        if (recovered != null) {
            recovered.reportSeatCounts();
            recovered.reportDistinctVisitors();
        }

        System.out.println("END OF PART 7");
        
        // ==================== PART 8: RUNNING THE PARK CONCURRENTLY ====================
        System.out.println("\n===== PART 8: RUNNING THE PARK CONCURRENTLY =====");

        Park busyPark = new Park("Concurrency Park");

        Ride giantSwing = new Ride("R10", "Giant Swing", 2, 1.30);
        Ride logFlume = new Ride("R11", "Log Flume", 3, 1.25);
        Show streetParade = new Show("S10", "Street Parade", 4, "16:00");

        busyPark.registerAttraction(giantSwing);
        busyPark.registerAttraction(logFlume);
        busyPark.registerAttraction(streetParade);

        giantSwing.assignOperator(s1);
        logFlume.assignOperator(s2);
        streetParade.assignOperator(s3);

        ArrayList<Visitor> crowd = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            crowd.add(new Visitor(300 + i, "Guest" + (i + 1), 18 + i, "STANDARD"));
        }
        for (Visitor visitor : crowd) {
            giantSwing.addVisitorToLine(visitor);
            logFlume.addVisitorToLine(visitor);
            streetParade.addVisitorToLine(visitor);
        }

        System.out.println("-- Starting three attractions at the same time --");

        ExecutorService pool = Executors.newFixedThreadPool(3);

        pool.submit(new Runnable() {
            @Override
            public void run() {
                for (int cycle = 1; cycle <= 3; cycle++) {
                    giantSwing.runCycle();
                }
            }
        });

        pool.submit(new Runnable() {
            @Override
            public void run() {
                for (int cycle = 1; cycle <= 3; cycle++) {
                    logFlume.runCycle();
                }
            }
        });

        pool.submit(new Runnable() {
            @Override
            public void run() {
                for (int cycle = 1; cycle <= 3; cycle++) {
                    streetParade.runCycle();
                }
            }
        });

        pool.shutdown();

        try {
            if (pool.awaitTermination(10, TimeUnit.SECONDS)) {
                System.out.println("-- All attractions have finished --");
            } else {
                System.out.println("-- Timed out waiting for the attractions --");
            }
        } catch (InterruptedException e) {
            System.out.println("Interrupted while waiting: " + e.getMessage());
        }

        int sumOfSeatCounts = giantSwing.getServedCount()
                + logFlume.getServedCount()
                + streetParade.getServedCount();

        System.out.println("Park-wide total from AtomicInteger : " + busyPark.getTotalVisitorsServed());
        System.out.println("Sum of per-attraction seat counts  : " + sumOfSeatCounts);

        System.out.println("END OF PART 8");





    }
}
