public class Exam extends PlanItem {
    private String course;
    private int examWeight;
    
    public Exam(String title, String course, int examWeight, int daysUntil, int estimatedHours) {
        super(title, daysUntil, estimatedHours);
        this.course = course;
        this.examWeight = examWeight;
    }
    
    public boolean isUrgent() {

        return daysUntil <= 5 && !completed;
    }
    
    public String getCategory() {
        return "Exam for " + course + " (" + examWeight + "%)";
    }
    
    public String toString() {
        return super.toString() + " [Exam, weight: " + examWeight + "%]";
    }
}
