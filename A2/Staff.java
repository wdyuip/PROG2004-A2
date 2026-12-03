/**
 * Part1: Staff class for park staff
 */
public class Staff {
    private String staffId;
    private String name;
    private String role;

    /**
     * Constructor for Staff
     * @param staffId numeric‑only staff id
     * @param name staff name
     * @param role staff job role
     */
    public Staff(String staffId, String name, String role) {
        if (!staffId.matches("^[0-9]+$")) {
            throw new IllegalArgumentException("Staff ID must contain digits only");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (role == null || role.isBlank()) {
            throw new IllegalArgumentException("Role cannot be empty");
        }
        this.staffId = staffId;
        this.name = name;
        this.role = role;
    }

    public String getStaffId() {
        return staffId;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    @Override
    public String toString() {
        return "Staff{ID='" + staffId + "', name='" + name + "', role='" + role + "'}";
    }
}