import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ThemePark {
    private String parkName;
    private List<Visitor> visitorList;
    private List<Staff> staffList;
    private List<Attraction> attractionList;
    private List<Ticket> ticketList;

    public ThemePark(String parkName) {
        this.parkName = parkName;
        visitorList = new ArrayList<>();
        staffList = new ArrayList<>();
        attractionList = new ArrayList<>();
        ticketList = new ArrayList<>();
    }

    public void addVisitor(Visitor visitor) {
        visitorList.add(visitor);
    }

    public void addStaff(Staff staff) {
        staffList.add(staff);
    }

    public void addAttraction(Attraction attraction) {
        attractionList.add(attraction);
    }

    public void addTicket(Ticket ticket) {
        ticketList.add(ticket);
    }

    // 根据游客id查找游客
    public Visitor findVisitorById(String id) {
        for (Visitor v : visitorList) {
            if (v.getVisitorId().equals(id)) {
                return v;
            }
        }
        return null;
    }

    // 游客按年龄升序排序，返回新列表
    public List<Visitor> getVisitorsSortedByAge() {
        return visitorList.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    // 计算门票总收入
    public double calculateTotalTicketRevenue() {
        double sum = 0;
        for (Ticket t : ticketList) {
            sum += t.getPrice();
        }
        return sum;
    }

    public List<Visitor> getVisitorList() {
        return visitorList;
    }

    public List<Staff> getStaffList() {
        return staffList;
    }

    public List<Attraction> getAttractionList() {
        return attractionList;
    }

    public List<Ticket> getTicketList() {
        return ticketList;
    }

    public String getParkName() {
        return parkName;
    }
}