public class _01_App {
    static void main() {

        final int THREAD_AMOUNT = 5;
        Thread[] threads = new Thread[THREAD_AMOUNT];

        for (int i = 0; i < THREAD_AMOUNT; i++) {
            threads[i] = new Thread(new _01_Worker(i + 1));
            threads[i].start();
        }
    }
}
