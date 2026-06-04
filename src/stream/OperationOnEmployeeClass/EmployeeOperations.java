package stream.OperationOnEmployeeClass;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class EmployeeOperations {
    static void main() {
        List<Employee> employees = getEmployees();


        Map<String, List<Employee>> collect = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        for (Map.Entry<String,List<Employee>> entry : collect.entrySet()){
            System.out.println(entry.getKey() +" : "+entry.getValue());
            System.out.println();
        }
        System.out.println(collect);
    }

    private static List<Employee> getEmployees() {
        Employee e1 = new Employee("a1","d1",25,10000);
        Employee e2 = new Employee("a2","d1",24,20000);
        Employee e3 = new Employee("a3","d2",25,30000);
        Employee e4 = new Employee("a4","d2",35,40000);
        Employee e5 = new Employee("a5","d2",26,50000);
        Employee e6 = new Employee("a6","d3",38,60000);

        List<Employee> employees = new ArrayList<>();
        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);
        employees.add(e5);
        employees.add(e6);
        return employees;
    }
}
