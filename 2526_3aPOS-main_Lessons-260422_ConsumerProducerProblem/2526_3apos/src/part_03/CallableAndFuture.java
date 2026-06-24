package _03_futureAndCallable;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableAndFuture {

    public static void main(String[] args) {
        CallableAndFuture callableAndFuture = new CallableAndFuture();
        callableAndFuture.go(); // call my methode
    }

    public void go(){
        System.out.println("Lets go ...");
        Launcher launcher = new Launcher();
        launcher.go();
    }

    // inner classes
    public class Launcher{
        public void go(){
            // generate a ExecutorService ...
            ExecutorService pool = Executors.newFixedThreadPool(5);
            // generate the worker
            List< Callable<Long> > workers = new ArrayList<>();
            // start all workers
            int steps = 400_000;
            for(int i = 0; i < 5; i++){
                workers.add(new Worker(i * steps, steps - 1)); //??
            }

            try {
                List<Future<Long>> results = pool.invokeAll(workers);

                BigInteger result = BigInteger.ZERO;

                for (Future<Long> future :  results) {
                    result = result.add(BigInteger.valueOf(future.resultNow()));
                }
                System.out.println("result: " + result);
            } catch (InterruptedException e) {
                System.out.println(e.getStackTrace());
            }
            pool.shutdown();
        }
    }

    // class Worker
    // Callable<Long>: the interface, and the type of CTOR? (
    // <Long>: <> means a Generic as Long

    public class Worker implements Callable<Long>{
        private int start;
        private int size;

        public Worker(int start, int size){
            this.start = start;
            this.size = size;
        }

        private boolean isPrim(int value){
            if(value % 2 == 0){
                return false;
            }
            // here are only odd numbers
            for(int i = 3; i*i < value; i += 2){
                if(value % i == 0){
                    return false;
                }
            }
            return true;
        }

        @Override
        public Long call() throws Exception {
            Long retValue = 0L;

            for(int i = start; i <= start + size; i++){
                if(isPrim(i)){
                    retValue += i; //autoboxing

                    // oldschool cast
                    //retValue += Long.valueOf(i);
                }
            }

            return retValue;
        }
    }


}
