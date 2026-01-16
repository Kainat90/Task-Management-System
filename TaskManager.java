import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

class TaskManager {
    public Map<Integer, Task> taskMap; // Key: taskId, Value: Task object
    public int nextId; // To generate unique task IDs

    // Constructor
    public TaskManager() {
        taskMap = new HashMap<>();
        nextId = 1; // Initial task ID
    }

    // Add a task
    public int addTask(String title, String description) {
        Task task = new Task(title, description);
        taskMap.put(nextId, task);
        return nextId++;  // Return the unique task ID and increment the task ID for the next task
    }

    // View all tasks
    public void viewTasks() {
        if (taskMap.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            // Display each task
            for (Map.Entry<Integer, Task> entry : taskMap.entrySet()) {
                System.out.println("Task ID: " + entry.getKey() + " - " + entry.getValue());
            }
        }

        // Wait for a few seconds (e.g., 3000 milliseconds = 3 seconds)
        try {
            Thread.sleep(3000); // Delay for 3 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Clear the console screen (This works in some terminals)
        clearConsole();
    }

    // Method to clear the console screen
    private void clearConsole() {

        try {
            String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                // For Windows
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Update task status by ID
    public void updateTaskStatus(int taskId, String status) {
        Task task = taskMap.get(taskId);
        if (task != null) {
            task.setStatus(status);
            System.out.println("Task ID " + taskId + " status updated to " + status + ".");
        } else {
            System.out.println("Task ID " + taskId + " not found.");
        }
    }

    // Delete a task by ID
    public void deleteTask(int taskId) {
        if (taskMap.containsKey(taskId)) {
            taskMap.remove(taskId);
            System.out.println("Task ID " + taskId + " deleted.");
        } else {
            System.out.println("Task ID " + taskId + " not found.");
        }
    }
}
