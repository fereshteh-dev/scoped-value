package ScopeValue;

import java.util.Random;

public class EcommerceScopedValue {
    private static final ScopedValue<String> REQUEST_ID = ScopedValue.newInstance();
    private static final ScopedValue<String> USER_ID = ScopedValue.newInstance();

     void main() {
        simulateHttpRequest("userOne");
        simulateHttpRequest("userTwo");
    }

    static void simulateHttpRequest(String userId) {
        var requestId = "req" + new Random().nextInt(1000);
        ScopedValue.where(REQUEST_ID, requestId)
                   .where(USER_ID, userId)
                   .run(() -> {
                       log("Start request");
                       processCart();
                       completePayment();
                       log("Request completed ");
                   });
    }

    static void processCart() { log("Cart validated"); }
    static void completePayment() { log("Payment done"); }

    static void log(String msg) {
        System.out.printf("[%s][%s] %s%n", REQUEST_ID.get(), USER_ID.get(), msg);
    }
}
