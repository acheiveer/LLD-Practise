package org.BonusImplementation;

public class Manager implements BonusStrategy{

    @Override
    public double CalculateBonus(Employee employee){
        return employee.getSalary()*0.2;
    }
}
