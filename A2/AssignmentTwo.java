import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AssignmentTwo {
    public static void main(String[] args) {
        try {
            // ========== PART 1 ==========
            System.out.println("===== PART 1 =====");
            Visitor v1 = new Visitor("1001", "Alice", 22);
            Visitor v2 = new Visitor("1002", "Bob", 30);
            Visitor v3 = new Visitor("1003", "Cindy", 18);
            Staff s1 = new Staff("2001", "Tom", "Ride Operator");

            System.out.println("Created Visitor 1: " + v1);
            System.out.println("Created Visitor 2: " + v2);
            System.out.println("Created Visitor 3: " + v3);
            System.out.println("Created Staff: " + s1);

            List<Visitor> visitorList = new ArrayList<>();
            visitorList.add(v1);
            visitorList.add(v2);
            visitorList.add(v3);

            System.out.println("\nVisitors before sort:");
            for (Visitor v : visitorList) {
                System.out.println(v);
            }

            Collections.sort(visitorList, (a, b) -> a.getAge() - b.getAge());
            System.out.println("\nVisitors sorted by age:");
            for (Visitor v : visitorList) {
                System.out.println(v);
            }

            // ========== PART 2 ==========
            System.out.println("\n===== PART 2 =====");
            Staff rideOp = new Staff("2002", "Jack", "Ride Operator");
            Ride rollerCoaster = new Ride("3001", "Roller Coaster", 2);
            rollerCoaster.setOperator(rideOp);

            Staff showOp = new Staff("2003", "Anna", "Show Host");
            Show magicShow = new Show("3002", "Magic Show", 3);
            magicShow.setOperator(showOp);

            Visitor vA = new Visitor("1004", "David", 25);
            Visitor vB = new Visitor("1005", "Ella", 21);
            Visitor vC = new Visitor("1006", "Frank", 27);

            rollerCoaster.addVisitorToQueue(vA);
            rollerCoaster.addVisitorToQueue(vB);
            rollerCoaster.runCycle();

            magicShow.addVisitorToQueue(vB);
            magicShow.addVisitorToQueue(vC);
            magicShow.runCycle();

            // ========== PART 3 ==========
            System.out.println("\n===== PART 3 =====");
            rollerCoaster.addVisitorToQueue(vA);
            rollerCoaster.addVisitorToQueue(vB);
            System.out.println("RollerCoaster queue empty? " + rollerCoaster.isQueueEmpty());
            System.out.println("RollerCoaster queue size: " + rollerCoaster.getQueueSize());
            System.out.println("Print queue content:");
            rollerCoaster.printQueue();

            // ========== PART 4 ==========
            System.out.println("\n===== PART 4 =====");
            System.out.println("Before clear queue, size: " + rollerCoaster.getQueueSize());
            rollerCoaster.clearQueue();
            System.out.println("After clear queue, size: " + rollerCoaster.getQueueSize());

            // ========== PART 5 ==========
            System.out.println("\n===== PART 5 =====");
            System.out.println("Before inspection: RollerCoaster is inspected? " + rollerCoaster.isInspected());
            rollerCoaster.performInspection();
            System.out.println("After performInspection: RollerCoaster is inspected? " + rollerCoaster.isInspected());
            rollerCoaster.runCycle();
            rollerCoaster.finishInspection();
            System.out.println("After finishInspection: RollerCoaster is inspected? " + rollerCoaster.isInspected());

            // ========== PART 6 ==========
            System.out.println("\n===== PART 6 =====");
            Staff rideOp2 = new Staff("2004", "Lily", "Ride Operator");
            Ride ferrisWheel = new Ride("3003", "Ferris Wheel", 4);
            ferrisWheel.setOperator(rideOp2);
            ferrisWheel.addVisitorToQueue(vC);
            ferrisWheel.addVisitorToQueue(vA);
            ferrisWheel.runCycle();
            ferrisWheel.performInspection();
            System.out.println("Ferris Wheel is inspected? " + ferrisWheel.isInspected());
            ferrisWheel.finishInspection();

            // ========== PART 7 ==========
            System.out.println("\n===== PART 7 =====");
            System.out.println("Testing Show (Show is NOT Inspectable):");
            System.out.println("Run magicShow normally:");
            magicShow.addVisitorToQueue(vA);
            magicShow.runCycle();

            // ========== PART 8 边界测试 ==========
            System.out.println("\n===== PART 8 =====");
            // 无操作员测试
            Ride noOpRide = new Ride("3004", "Test Ride No Operator", 2);
            noOpRide.addVisitorToQueue(vA);
            noOpRide.runCycle();

            // 空队列测试
            Ride emptyQueueRide = new Ride("3005", "Empty Queue Ride", 2);
            emptyQueueRide.setOperator(rideOp);
            emptyQueueRide.runCycle();

            // 检修状态测试
            noOpRide.performInspection();
            noOpRide.runCycle();
            noOpRide.finishInspection();

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}