package org.BonusImplementation;
import java.util.*;


public class Main {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();
//      List<String> names = Arrays.asList("Prabhakar", "prince", "pawan", "prakash", "Aman");
//      Random rad = new Random();
//      for(int i=0;i<5;i++){
//          String name = names.get(i);
//          Double salarys = 5000.0 + i;
//         employees.add(new Employee(name, salarys, "Manager"));
//
//      }

//      for(Employee emp:employees){
//          System.out.println(emp);
//      }

      // get the employees whose salary is above 5001 and in sorted order
//        List<Employee> highSalary = employees.stream()
//                .filter(e -> e.getSalary()>5001)
//                .sorted(Comparator.comparingDouble(Employee :: getSalary))
//                .collect(Collectors.toList());
//      highSalary.forEach(System.out::println);

        employees.add(new Employee("Prabhakar", 800000.0, "Manager", new Manager()));
        employees.add(new Employee("shad", 4546465.0, "Developer", new Developer()));
        employees.add(new Employee("hsjhjf", 3464366.0, "Tester", new Tester()));
        employees.add(new Employee("hjhsjk", 644346.0, "Manager", new Manager()));
        employees.add(new Employee("yiryoew", 806300.0, "Developer", new Developer()));
        employees.add(new Employee(";asfdljfkls", 8345000.0, "Manager", new Manager()));
        employees.add(new Employee("hfsda", 845000.0, "Tester", new Tester()));

        for(Employee emp : employees){
            System.out.println(emp);
            System.out.println("Bonus = " + emp.CalculateBonuss());
            System.out.println("--------------------------------");
        }


    }

}


















