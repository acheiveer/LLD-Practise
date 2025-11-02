package org.BonusImplementation;

public class Tester implements BonusStrategy{

    @Override
    public double CalculateBonus(Employee employee){
        return employee.getSalary()*0.1;
    }
}
