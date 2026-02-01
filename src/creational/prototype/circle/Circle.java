package creational.prototype.circle;

public class Circle implements Cloneable {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
        System.out.println("Costly operation: Creating circle");
    }

    public double getRadius() {
        return this.radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            System.out.println("Error while cloning" + e);
            return null;
        }
    }
}
