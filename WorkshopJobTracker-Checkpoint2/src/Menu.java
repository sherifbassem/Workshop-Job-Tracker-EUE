public class Menu {

    public static void run(String role) {
        boolean running = true;

        while (running) {
            showMenu(role);
            int choice = InputHelper.readInt("Choose an option: ", 1, 7);

            switch (choice) {
                case 1:
                    JobManager.addJob();
                    break;
                case 2:
                    JobManager.viewAllJobs();
                    break;
                case 3:
                    JobManager.searchByPlate();
                    break;
                case 4:
                    JobUpdater.updateStatus();
                    break;
                case 5:
                    System.out.println("Logged out.");
                    running = false;
                    break;
                case 6:
                    if (role.equals("owner")) {
                        OwnerTools.showTotalIncome();
                    } else {
                        System.out.println("Only the owner can use this option.");
                    }
                    break;
                case 7:
                    if (role.equals("owner")) {
                        OwnerTools.deleteJob();
                    } else {
                        System.out.println("Only the owner can use this option.");
                    }
                    break;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    private static void showMenu(String role) {
        System.out.println();
        System.out.println("------ MAIN MENU ------");
        System.out.println("1. Add a new job");
        System.out.println("2. View all jobs");
        System.out.println("3. Search by car plate");
        System.out.println("4. Update job status");
        System.out.println("5. Logout");
        if (role.equals("owner")) {
            System.out.println("6. Show total income (owner)");
            System.out.println("7. Delete a job (owner)");
        }
        System.out.println("-----------------------");
    }
}
