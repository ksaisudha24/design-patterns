package structural.proxy.security;

public class EmployeeDao {

    public void getEmployee(String id) {
        System.out.println("Getting employee with id: " + id);
    }

    public void createEmployee(String id, String name) {
        System.out.println("Creating employee with id and name: " + id + " " + name);
    }

    public void deleteEmployee(String id) {
        System.out.println("Deleting employee with id: " + id);
    }
}
