package bt03;

public class PartTimeEmployee extends Employee {
    private int workingHours;
    private double hourlyRate = 25000;

    public int getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(int workingHours) {
        this.workingHours = workingHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }
    public PartTimeEmployee(int id, String name, int workingHours) {
        super(id, name);
        this.workingHours = workingHours;
    }
    @Override
    double calculateSalary() {
        return workingHours * hourlyRate;
    }
}
