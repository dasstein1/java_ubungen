public class SimpleSingleton {
    private static SimpleSingleton instance;

    private SimpleSingleton() {

    }

    // is ok, but not thread safe
    public static SimpleSingleton getInstance() {
        if (instance == null) {
            instance = new SimpleSingleton();
        }
        return instance;
    }
}
