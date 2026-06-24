public class ThreadSingletonPartA {
    private static ThreadSingletonPartA instance;

    private ThreadSingletonPartA() {}

    // Thread Safe: But not the best, because ...
    public static synchronized ThreadSingletonPartA getInstance() {
        if (instance == null) {
            instance = new ThreadSingletonPartA();
        }
        return instance;
    }
}
