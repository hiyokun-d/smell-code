package ooAbuser.before;

public abstract class Employee {

    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name   = name;
        this.salary = salary;
    }

    public String getName() { return name; }

    public abstract double calculatePay();
    public abstract String getRoleDescription();
}
