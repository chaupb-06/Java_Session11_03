package bt03;

public class FullTimeEmployee extends Employee implements BonusEligible {
    private double salary;
    public FullTimeEmployee(int id, String name, double salary) {
        super(id, name);
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public double calculateBonus(double amount) {
        if (amount > 20000000) {
            return amount * 0.1;
        }
        else if (amount > 15000000) {
            return amount * 0.075;
        }
        else if (amount > 10000000) {
            return amount * 0.05;
        }
        return 0;
    }

    @Override
    double calculateSalary() {
        return salary;
    }
}