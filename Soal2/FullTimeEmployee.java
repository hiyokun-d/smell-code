package ooAbuser.before;

public class FullTimeEmployee extends Employee {

    public FullTimeEmployee(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculatePay() {
        return salary + (salary * 0.2);
    }

    @Override
    public String getRoleDescription() {
        return "Full Time Employee with benefits";
    }
}
