package ScopeValue;

import java.util.concurrent.Executors;

import static java.lang.IO.println;

public class ScopedValueCallAndMultiBindingVirtualThread {

    static final ScopedValue<String> USER_CONTEXT = ScopedValue.newInstance();
    static final ScopedValue<String> TENANT_CONTEXT = ScopedValue.newInstance();

     void main() throws Exception {

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {

            var future1 = executor.submit(() ->
                    ScopedValue
                            .where(USER_CONTEXT, "userA")
                            .where(TENANT_CONTEXT, "tenant1")
                            .call(() -> processOrder(2, 100))
            );

            var future2 = executor.submit(() ->
                    ScopedValue
                            .where(USER_CONTEXT, "userB")
                            .where(TENANT_CONTEXT, "tenant2")
                            .call(() -> processOrder(5, 80))
            );

            double total1 = future1.get();
            double total2 = future2.get();

            System.out.printf("%nFinal totals:%nUserA: %.2f%nUserB: %.2f%n",
                    total1, total2);

            // out of scope
            println("\nIs USER_CONTEXT bound? " + USER_CONTEXT.isBound() );

           // println( USER_CONTEXT.get());
        }
    }

    static double processOrder(int quantity, double pricePerItem) {
        String user = USER_CONTEXT.get();
        String tenant = TENANT_CONTEXT.get();

        System.out.printf("[%s | %s] Processing %d items @ %.2f each%n",
                user, tenant, quantity, pricePerItem);

        double subtotal = quantity * pricePerItem;
        double tax = subtotal * 0.09;
        double total = subtotal + tax;

        System.out.printf("[%s] Subtotal=%.2f, Tax=%.2f, Total=%.2f%n",
                user, subtotal, tax, total);
        return total;
    }
}