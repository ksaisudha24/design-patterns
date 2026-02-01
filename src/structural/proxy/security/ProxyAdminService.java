package structural.proxy.security;

import java.util.Objects;

public class ProxyAdminService {
    private final EmployeeDao employeeDao;
    private final String role;

    public ProxyAdminService(EmployeeDao employeeDao, String role) {
        this.employeeDao = employeeDao;
        this.role = role;
    }

    public void getEmployee(String id) {
        if (Objects.equals(this.role, "ADMIN") || Objects.equals(this.role, "USER")) {
            employeeDao.getEmployee(id);
        } else {
            throw new IllegalArgumentException("Not allowed to get employee data");
        }
    }

    public void createEmployee(String id, String name) {
        if (Objects.equals(this.role, "ADMIN")) {
            employeeDao.createEmployee(id, name);
        } else {
            throw new IllegalArgumentException("Not allowed to get employee data");
        }
    }

    public void deleteEmployee(String id) {
        if (Objects.equals(this.role, "ADMIN")) {
            employeeDao.deleteEmployee(id);
        } else {
            throw new IllegalArgumentException("Not allowed to get employee data");
        }
    }
}
