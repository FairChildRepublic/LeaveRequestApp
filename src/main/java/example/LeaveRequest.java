package example;

import java.time.LocalDate;

/**
 * Simple model class (JavaBean) to store leave request data.
 * This acts as the 'M' in MVC, holding data without logic.
 */
public class LeaveRequest {
    private String name;
    private String startDate;  // As string, but we'll parse to LocalDate for validation
    private String endDate;
    private String reason;

    // Constructor
    public LeaveRequest(String name, String startDate, String endDate, String reason) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
    }

    // Getters (no setters needed for this assignment, as data is immutable post-creation)
    public String getName() {
        return name;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getReason() {
        return reason;
    }

    // Helper method for validation (could be in Servlet, but here for modularity)
    public boolean isValid() {
        try {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            return !start.isAfter(end);  // True if start <= end
        } catch (Exception e) {
            return false;  // Invalid date format
        }
    }
}