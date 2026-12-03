/**
 * Part1: Visitor class represent park visitor
 */
public class Visitor implements Comparable<Visitor> {
    private String visitorId;
    private String name;
    private int age;

    /**
     * Constructor for Visitor
     * @param visitorId numeric‑only id
     * @param name visitor name
     * @param age visitor age
     */
    public Visitor(String visitorId, String name, int age) {
        // ID只能是数字校验
        if (!visitorId.matches("^[0-9]+$")) {
            throw new IllegalArgumentException("Visitor ID must contain digits only");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }
        this.visitorId = visitorId;
        this.name = name;
        this.age = age;
    }

    public String getVisitorId() {
        return visitorId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    /**
     * Compare visitor by age for sorting
     * @param other another visitor
     * @return compare result
     */
    @Override
    public int compareTo(Visitor other) {
        return Integer.compare(this.age, other.age);
    }

    /**
     * Two visitors are same if visitorId equal
     * @param o object
     * @return true if same visitor
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Visitor visitor = (Visitor) o;
        return visitorId.equals(visitor.visitorId);
    }

    @Override
    public int hashCode() {
        return visitorId.hashCode();
    }

    @Override
    public String toString() {
        return "Visitor{ID='" + visitorId + "', name='" + name + "', age=" + age + "}";
    }
}