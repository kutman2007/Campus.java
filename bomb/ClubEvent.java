public class ClubEvent extends PlanItem {
    private String club;
    private String location;
    
    public ClubEvent(String title, String club, String location, int daysUntil, int estimatedHours) {
        super(title, daysUntil, estimatedHours);
        this.club = club;
        this.location = location;
    }
    
    public boolean isUrgent() {
        return daysUntil <= 1 && !completed;
    }
    
    public String getCategory() {
        return club + " event";
    }
    
    public String toString() {
        return super.toString() + " at " + location;
    }
}