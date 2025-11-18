package ScopeValue;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static java.lang.IO.println;

public class ThreadLocalLeakDetail {
    private static final ThreadLocal<String> USER_ID = new ThreadLocal<>();

    void main() throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(1);
        pool.submit(() -> {
            USER_ID.set("user2025");
            processOrder();
            // forget to remove

        }).get();

        // reuse thread from pool
        pool.submit(() -> {
            println("Value  is :" + USER_ID.get());
        }).get();

        pool.shutdown();
    }

    static void processOrder() {
        println("Processing for " + USER_ID.get());
    }
}
