package function;

import app.model.Employee;

public class FunctionalServiceHandler {

    public static void main(String[] args) {

        checkFunctionalService();
    }

    public static void checkFunctionalService() {
        // Functional interface with lamda implementation

        FunctionService<Employee> employeeFunctionService
                = e -> "emp id" + e.getId();

        // other way without lambda
        FunctionService<Employee> employeeFunctionService2
                = new FunctionService<Employee>() {
            @Override
            public String toString(Employee employee) {
                return "x";
            }
        };
        Employee emp = new Employee(100, "Santosh", "s@gmail.com");

        IO.println(employeeFunctionService.toString(emp));
    }


}
