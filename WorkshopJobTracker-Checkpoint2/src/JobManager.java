public class JobManager {

    public static final int MAX_JOBS = 100;

    public static Job[] jobs = new Job[MAX_JOBS];
    public static int jobCount = 0;
    public static int nextId = 1;

    public static void addJob() {
        if (jobCount == MAX_JOBS) {
            System.out.println("The job list is full.");
            return;
        }

        String name = InputHelper.readText("Customer name: ");
        String plate = InputHelper.readText("Car plate: ").toUpperCase();
        String problem = InputHelper.readText("Problem: ");
        double cost = InputHelper.readCost("Cost: ");

        jobs[jobCount] = new Job(nextId, name, plate, problem, cost);
        jobCount++;

        System.out.println("Job added. Job ID: " + nextId);
        nextId++;
    }

    public static void viewAllJobs() {
        if (jobCount == 0) {
            System.out.println("There are no jobs yet.");
            return;
        }

        for (int i = 0; i < jobCount; i++) {
            System.out.println(jobs[i]);
        }
    }

    public static void searchByPlate() {
        String plate = InputHelper.readText("Enter car plate: ").toUpperCase();
        boolean found = false;

        for (int i = 0; i < jobCount; i++) {
            if (jobs[i].getPlate().equals(plate)) {
                System.out.println(jobs[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No job found with that plate.");
        }
    }

    public static int findIndexById(int id) {
        for (int i = 0; i < jobCount; i++) {
            if (jobs[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

    public static Job findById(int id) {
        int index = findIndexById(id);
        if (index == -1) {
            return null;
        }
        return jobs[index];
    }
}
