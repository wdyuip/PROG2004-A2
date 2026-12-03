/**
 * Part2: Toilet, not an attraction, implements Inspectable
 */
public class Toilet implements Inspectable {
    private boolean inspected;

    @Override
    public void performInspection() {
        inspected = true;
        System.out.println("Toilet has been inspected.");
    }

    @Override
    public boolean isInspected() {
        return inspected;
    }
}