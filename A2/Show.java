/**
 * Part2: Show subclass, NOT inspectable
 */
public class Show extends Attraction {
    public Show(String attractionId, String name, int batchSize) {
        super(attractionId, name, batchSize);
    }

    @Override
    public void runCycle() {
        if (operator == null) {
            System.out.println(getName() + " cannot run: no operator.");
            return;
        }
        System.out.println("\n---- Run cycle for " + getName() + " ----");
        int count = 0;
        while (!waitingQueue.isEmpty() && count < getBatchSize()) {
            Visitor v = waitingQueue.poll();
            System.out.println("Serving visitor: " + v);
            count++;
        }
        incrementCycle();
    }
}