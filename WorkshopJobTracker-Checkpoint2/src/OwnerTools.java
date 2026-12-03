public class OwnerTools {

    public static void showTotalIncome() {
        double total = addCosts(0);
        double rounded = Math.round(total * 100) / 100.0;
        System.out.println("Total income: " + rounded);
    }

    public static double addCosts(int index) {
        if (index >= JobManager.jobCount) {
            return 0;
        }
        return JobManager.jobs[index].getCost() + addCosts(index + 1);
    }

    public static void deleteJob() {
        if (JobManager.jobCount == 0) {
            System.out.println("There are no jobs yet.");
            return;
        }

        int id = InputHelper.readInt("Enter Job ID to delete: ", 1, Integer.MAX_VALUE);
        int index = JobManager.findIndexById(id);

        if (index == -1) {
            System.out.println("No job found with that ID.");
            return;
        }

        for (int i = index; i < JobManager.jobCount - 1; i++) {
            JobManager.jobs[i] = JobManager.jobs[i + 1];
        }
        JobManager.jobs[JobManager.jobCount - 1] = null;
        JobManager.jobCount--;

        System.out.println("Job deleted.");
    }
}
