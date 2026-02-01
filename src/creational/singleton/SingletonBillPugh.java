package creational.singleton;

public class SingletonBillPugh {
    private static SingletonBillPugh instance;
    private SingletonBillPugh() {}
    private static class Singleton {
        private static final SingletonBillPugh INSTANCE = new SingletonBillPugh();
    }
    public static SingletonBillPugh getInstance() {
        return Singleton.INSTANCE;
    }
}
