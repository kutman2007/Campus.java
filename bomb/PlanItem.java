public class PlanItem {
    protected String title;
    protected int daysUntil;
    protected int estimatedHours;
    protected boolean completed;
    
    public PlanItem(String title, int daysUntil, int estimatedHours) {
        this.title = title;
        this.daysUntil = daysUntil;
        this.estimatedHours = estimatedHours;
        this.completed = false;
    }
    
    public String getTitle() {
        return title;
    }
    
    public int getDaysUntil() {
        return daysUntil;
    }
    
    public int getEstimatedHours() {
        return estimatedHours;
    }
    
    public boolean isCompleted() {
        return completed;
    }
    
    public void markCompleted() {
        this.completed = true;
    }
    
    public boolean isUrgent() {
        return daysUntil <= 2 && !completed;
    }
    
    public String getCategory() {
        return "General";
    }
    
    public String toString() {
        return title + " (" + getCategory() + ") - " + estimatedHours + "h, due in " + daysUntil + " days" + 
               (completed ? " [DONE]" : isUrgent() ? " [URGENT!]" : "");
    }
}