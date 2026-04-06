package ooAbuser.before;

public class PartTimeEmployee extends Employee {

    public PartTimeEmployee(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculatePay() {
        return salary + (salary * 0.1);
    }

    @Override
    public String getRoleDescription() {
        return "Part Time Employee with limited benefits";
    }
}
