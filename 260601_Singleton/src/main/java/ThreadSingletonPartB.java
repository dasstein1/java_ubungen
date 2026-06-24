public class ThreadSingletonPartB {
    private static ThreadSingletonPartB instance;

    private ThreadSingletonPartB() {}

    public static ThreadSingletonPartB getInstance() {
        if (instance == null) { // double check is that ok?
            synchronized (ThreadSingletonPartB.class) {
                if (instance == null) {
                    instance = new ThreadSingletonPartB();
                }
            }
        }
        return instance;
    }
}
