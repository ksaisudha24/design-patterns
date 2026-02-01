package creational.prototype.employee;

public class EmployeeClient {

    public static void main(String[] args) {
        Address address = new Address("st1", "518002");
        Employee employee = new Employee("Emp1", address);

        Employee employee2 = (Employee) employee.clone();
        employee2.setName("Emp2");
        employee2.getAddress().setStreet("st2");

        System.out.println(employee);
        System.out.println(employee2);
    }
}
