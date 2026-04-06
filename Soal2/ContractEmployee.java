package ooAbuser.before;

public class ContractEmployee extends Employee {

    public ContractEmployee(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculatePay() {
        return salary;
    }

    @Override
    public String getRoleDescription() {
        return "Contract Employee";
    }
}
