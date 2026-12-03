public class Job {

    private int id;
    private String customerName;
    private String plate;
    private String problem;
    private int status;
    private double cost;

    public Job(int id, String customerName, String plate, String problem, double cost) {
        this.id = id;
        this.customerName = customerName;
        this.plate = plate;
        this.problem = problem;
        this.cost = cost;
        this.status = 1;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPlate() {
        return plate;
    }

    public String getProblem() {
        return problem;
    }

    public int getStatus() {
        return status;
    }

    public double getCost() {
        return cost;
    }

    public boolean setStatus(int status) {
        if (status < 1 || status > 4) {
            return false;
        }
        this.status = status;
        return true;
    }

    public String getStatusName() {
        switch (status) {
            case 1:
                return "Waiting";
            case 2:
                return "In progress";
            case 3:
                return "Completed";
            case 4:
                return "Collected";
            default:
                return "Unknown";
        }
    }

    public String toString() {
        return "ID: " + id
                + " | Customer: " + customerName
                + " | Plate: " + plate
                + " | Problem: " + problem
                + " | Status: " + getStatusName()
                + " | Cost: " + cost;
    }
}
