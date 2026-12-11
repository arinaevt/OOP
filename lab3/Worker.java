public abstract class Worker {
    private final String name;
    private int shiftHours;
    private double earnings;
    private boolean working;
    private double penalty;

    public Worker(String name) {
        this.name = name;
        this.shiftHours = 0;
        this.earnings = 0;
        this.working = false;
        this.penalty = 0;
    }

    public String getName() {
        return name;
    }

    public int getShiftHours() {
        return shiftHours;
    }

    public double getEarnings() {
        return earnings;
    }

    public boolean isWorking() {
        return working;
    }

    public double getPenalty() {
        return penalty;
    }

    public void setShiftHours(int hours) {
        this.shiftHours = hours;
    }

    public void startWork() {
        this.working = true;
    }

    public void endWork() {
        this.working = false;
        this.earnings += shiftHours * 300 - penalty;
        this.penalty = 0;
        this.shiftHours = 0;
    }

    public void addPenalty(double amount) {
        this.penalty += amount;
    }

    public abstract String getRole();
}
