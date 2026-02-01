package creational.prototype.circle;

public class CircleClient {
    public static void main(String[] args) {
        Circle circle = new Circle(12.0);
        System.out.println("Circle radius: " +  circle.getRadius());

        Circle clonedCircle = (Circle) circle.clone();
        clonedCircle.setRadius(24.0);
        System.out.println("Cloned circle radius: " +  clonedCircle.getRadius());

    }
}
