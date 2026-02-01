package structural.proxy.security;

public class EmployeeClient {
    public static void main(String[] args) {
        EmployeeDao employeeDao = new EmployeeDao();
        ProxyAdminService proxyAdminService = new ProxyAdminService(employeeDao, "ADMIN");
        proxyAdminService.createEmployee("1", "emp1");
        proxyAdminService.getEmployee("1");
        proxyAdminService.deleteEmployee("1");

        ProxyAdminService proxyAdminService1 = new ProxyAdminService(employeeDao, "USER");
        proxyAdminService1.getEmployee("1");
        proxyAdminService1.deleteEmployee("1");
    }
}
