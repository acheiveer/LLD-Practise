package org.BonusImplementation;

public class Developer implements BonusStrategy{

    @Override
    public double CalculateBonus(Employee employee){
        return employee.getSalary()*0.15;
    }
}
