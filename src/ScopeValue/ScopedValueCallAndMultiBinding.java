package ScopeValue;

import static java.lang.IO.println;

public class ScopedValueCallAndMultiBinding {

    static final ScopedValue<String> USER_CONTEXT = ScopedValue.newInstance();
    static final ScopedValue<String> TENANT_CONTEXT = ScopedValue.newInstance();

    void main() {


        String userId = "user123";
        String tenantId = "tenant1";


        var totalPrice = ScopedValue
                .where(USER_CONTEXT, userId)
                .where(TENANT_CONTEXT, tenantId)
                .call(() -> processOrder(3, 250));

        println("Final price returned from scope: " + totalPrice);

        //out of scope
        println("Is USER_CONTEXT bound? " + USER_CONTEXT.isBound());
    }

    static double processOrder(int quantity, double pricePerItem) {
        System.out.printf("Processing order for %s on %s...%n",
                USER_CONTEXT.get(), TENANT_CONTEXT.get());

        double subtotal = quantity * pricePerItem;
        double tax = subtotal * 0.09;
        double total = subtotal + tax;

        System.out.printf("Subtotal=%.2f, Tax=%.2f%n", subtotal, tax);
        return total;
    }
}
