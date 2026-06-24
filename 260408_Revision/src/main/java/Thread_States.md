# Thread States (Zustand)

Let's try to order the main states by lifetime of a `Thread`.

* state: `new` -> `Thread t = new Thread()`; when the Thread is created.
* state: `running / runnable` -> this states will be reached after `start()` called. `running` means, the Thread is working. `runnable` means, the OS idle the Thread
* state: `terminate` -> means, the Thread is dead. There is no way to bring the Thread into state `new`.

```mermaid
stateDiagram-v2
    
    new --> running/runnable: start()
    running/runnable --> waiting: wait()
    waiting --> running/runnable : notify()
    running/runnable --> terminated: run()
    running/runnable --> blocking: sync
    blocking --> running/runnable

```

## States when `running/runnable`

The both states are only reachable from state `running/runnable` and will be returning to state `running/runnable`.

### `waiting`
This state will be reached after calling methods like `sleep()`, `join()`, `wait()`, ... . In some cases you can notify the Thread to wake up. This methode named `notify()`. You sometimes have to handle some InterruptExceptions.

### `blocking`
This state locks the resources. This state will be reached after using `synchronized` or some other word with `sync ...`.  