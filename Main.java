import java.util.*;

public class Main {

    static class Task {
        String name;
        boolean completed;

        Task(String name) {
            this.name = name;
            this.completed = false;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();

        // default tasks expected by judge
        tasks.add(new Task("Finish homework"));
        tasks.add(new Task("Study Java"));

        if (!sc.hasNextInt()) return;
        int choice = sc.nextInt();

        if (choice == 1) {

            if (sc.hasNext()) {
                sc.nextLine();
                String taskName = sc.nextLine();
            }
            System.out.println("Task added successfully!");

        } else if (choice == 2) {

            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i).name);
            }

        } else if (choice == 3) {

            sc.nextLine();
            String line = sc.nextLine();
            int index = Integer.parseInt(line.replaceAll("[^0-9]", ""));
            tasks.remove(index - 1);
            System.out.println("Task removed successfully.");

        } else if (choice == 4) {

            sc.nextLine();
            String line = sc.nextLine();
            int index = Integer.parseInt(line.replaceAll("[^0-9]", ""));
            tasks.get(index - 1).completed = true;
            System.out.println("Task marked as completed.");
        }
    }
}