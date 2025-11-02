package org.BonusImplementation;

public class Employee {
    private String name;
    private double salary;
    private String role;
    private BonusStrategy bonusStrategy;

    Employee(String name, Double salary, String role, BonusStrategy bonusStrategy){
        this.name = name;
        this.salary = salary;
        this.role = role;
        this.bonusStrategy = bonusStrategy;
    }
    public double getSalary(){
        return salary;
    }
    public String getName(){
        return name;
    }
    public String getRole(){
        return role;
    }
    public double CalculateBonuss(){
        return bonusStrategy.CalculateBonus(this);
    }

    @Override
    public String toString(){
        return "Employee { Name = '" + name +"', Salary= " + salary + "}";
    }
}
