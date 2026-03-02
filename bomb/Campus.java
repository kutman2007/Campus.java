import java.util.ArrayList;

public class Campus {
    public static void main(String[] args) {
        System.out.println("----- CAMPUS LIFE PLANNER 2.0------ ");
        
        ArrayList<PlanItem> myPlans = new ArrayList<>();
        
        myPlans.add(new Assignment("Lab 5", "OOP", "programming", 2, 4));
        myPlans.add(new Assignment("Problem Set 3", "Math", "homework", 4, 3));
        myPlans.add(new Exam("Midterm", "OOP", 30, 7, 8));
        myPlans.add(new Exam("Final Exam", "Math", 50, 14, 10));
        myPlans.add(new ClubEvent("Meeting", "Chess Club", "Room 201", 1, 2));
        myPlans.add(new ClubEvent("Tournament", "Basketball", "Gym", 3, 3));
        

        System.out.println("---- ALL MY PLANS ------");
        for (PlanItem item : myPlans) {
            System.out.println(item);
        }
        System.out.println();
        

        PlanItem mostUrgent = null;
        for (PlanItem item : myPlans) {
            if (!item.isCompleted() && item.isUrgent()) {
                if (mostUrgent == null || item.getDaysUntil() < mostUrgent.getDaysUntil()) {
                    mostUrgent = item;
                }
            }
        }
        
        System.out.println("-----MOST URGENT ITEM-----");
        if (mostUrgent != null) {
            System.out.println(mostUrgent.getTitle() + " - due in " + mostUrgent.getDaysUntil() + " days");
        } else {
            System.out.println("No urgent items");
        }
        System.out.println();
        

        int totalHours = 0;
        for (PlanItem item : myPlans) {
            if (!item.isCompleted()) {
                totalHours += item.getEstimatedHours();
            }
        }
        System.out.println("----- REMAINING TIME------");
        System.out.println("Total hours: " + totalHours);
        System.out.println();

        System.out.println("----- MARKING LAB 5 AS COMPLETED------");
        myPlans.get(0).markCompleted();
        System.out.println("Updated: " + myPlans.get(0));

        int newTotal = 0;
        for (PlanItem item : myPlans) {
            if (!item.isCompleted()) {
                newTotal += item.getEstimatedHours();
            }
        }
        System.out.println("New total remaining: " + newTotal + " hours");
    }
}