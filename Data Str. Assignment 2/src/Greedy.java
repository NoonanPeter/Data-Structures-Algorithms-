import java.util.LinkedList;

public class Greedy {

    public static LinkedList<Activity> activitySelection(LinkedList<Activity> activities) {
        // TASK 1.B.a

        // Initialize a list to store selected activities
        LinkedList<Activity> selected = new LinkedList<>();
        selected.add(activities.get(0)); // Add the first activity (sorted by finish time)

        // Track the last selected activity
        Activity last = activities.get(0);

        // Iterate through the remaining activities
        for (int i = 1; i < activities.size(); i++) {
            Activity current = activities.get(i);
            // If the current activity starts after or when the last one finishes
            if (current.start >= last.finish) {
                selected.add(current); // Select the current activity
                last = current;        // Update the last selected activity
            }
        }
        return selected; // Return the list of selected activities
    }

    public static LinkedList<Integer> makeChange(int amount, int[] denominations) {

        // TASK 1.B.b
        // Initialize a list to store the result
        LinkedList<Integer> result = new LinkedList<>();

        // Iterate through the denominations (assumed sorted in descending order)
        for (int denomination : denominations) {
            // Add as many of the current denomination as possible
            while (amount >= denomination) {
                amount -= denomination;   // Reduce the amount
                result.add(denomination); // Add the denomination to the result
            }
        }

        return result; // Return the list of denominations used
    }

    public static void main(String[] args) {
        LinkedList<Activity> activities = new LinkedList<>();
        activities.add(new Activity(1, 1, 4));
        activities.add(new Activity(2, 3, 5));
        activities.add(new Activity(3, 0, 6));
        activities.add(new Activity(4, 5, 7));
        activities.add(new Activity(5, 3, 8));
        activities.add(new Activity(6, 5, 9));
        activities.add(new Activity(7, 6, 10));
        activities.add(new Activity(8, 8, 11));
        activities.add(new Activity(9, 8, 12));
        activities.add(new Activity(10, 2, 13));
        activities.add(new Activity(11, 12, 14));
        activitySelection(activities).forEach(a -> a.print());

        System.out.println();
        makeChange(1234, new int[]{5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1}).forEach(i -> System.out.println(i));
    }
}
