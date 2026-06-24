# Threads Revision

* class Thread
* interface Runnable
    * functional with one methode `run()`

* `start()` methode to start a thread
* Process vs Thread discussed
* atomic processing within a thread
* `start()` vs `run()`

* how to implemenet a threading task
    * `Thread t = new Thread()` + some Runnable
    * `Thread t = new MyThread()` as my extended class
    * ```java
    Thread t = new Thread(new Runnable(){
        @Override
        public void run(){
            // code here
        }
    })
    ```

## Examples

This is a quite simple example of a Thread and waiting of finishing.

```java

Thread t = new Thread(
    () -> {
        // do something as thread
    });
   
// start the thread   
t.start();

// wait until the thread is finished
t.join();

```

This is the same Example as above, but with one main change - the thread sleeps for a time.

```java

Thread t = new Thread(
    () -> {
        // do something as thread
        // you may need a try-catch block ...
        Thread.sleep(100); // sleeps for 100ms
    });
   
// start the thread   
t.start();

// wait until the thread is finished
t.join();

```