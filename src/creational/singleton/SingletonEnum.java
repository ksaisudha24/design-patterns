package creational.singleton;

public enum SingletonEnum {
    INSTANCE;
    public void doSomething() {
        System.out.println("Doing something");
    }
}


class SingletonEnumDemo {
    public static void main(String[] args) {
        SingletonEnum s = SingletonEnum.INSTANCE;
        s.doSomething();
    }
}