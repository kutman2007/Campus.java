public class Assignment extends PlanItem {
    private String course;
    private String type;
    
    public Assignment(String title, String course, String type, int daysUntil, int estimatedHours) {
        super(title, daysUntil, estimatedHours);
        this.course = course;
        this.type = type;
    }
    
    public String getCourse() {
        return course;
    }
    
    public boolean isUrgent() {

        return daysUntil <= 3 && !completed;
    }
    
    public String getCategory() {
        return "Assignment for " + course;
    }
    
    public String toString() {
        return super.toString() + " [" + type + "]";
    }
}