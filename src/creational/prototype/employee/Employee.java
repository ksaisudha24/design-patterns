package creational.prototype.employee;

public class Employee implements Cloneable {
    private String name;

    private Address address;


    public Employee(String name, Address address) {
        this.name = name;
        this.address = address;
        System.out.println("Performed costly employee creation");
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return this.address;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", address=" + address +
                '}';
    }

    @Override
    public Object clone() {
        try {
            Employee cloned = (Employee) super.clone();
            cloned.address = (Address) this.address.clone();
            return cloned;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}
