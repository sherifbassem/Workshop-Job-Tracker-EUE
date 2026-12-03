public class JobUpdater {

    public static void updateStatus() {
        if (JobManager.jobCount == 0) {
            System.out.println("There are no jobs yet.");
            return;
        }

        int id = InputHelper.readInt("Enter Job ID: ", 1, Integer.MAX_VALUE);
        Job job = JobManager.findById(id);

        if (job == null) {
            System.out.println("No job found with that ID.");
            return;
        }

        System.out.println("1 = Waiting, 2 = In progress, 3 = Completed, 4 = Collected");
        int newStatus = InputHelper.readInt("Enter new status (1-4): ", 1, 4);
        job.setStatus(newStatus);

        System.out.println("Status updated to " + job.getStatusName() + ".");
    }
}
