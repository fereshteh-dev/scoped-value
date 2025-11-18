package ScopeValue;//package ScopeValue;
//
//import java.lang.ScopedValue;
//import java.util.concurrent.StructuredTaskScope;
//import java.util.concurrent.ExecutionException;
//
//public class ScopedValueOnlineShop {
//
//
//    private static final ScopedValue<Double> TAX_RATE = ScopedValue.newInstance();
//
//    public static void main(String[] args) {
//        Order order = new Order("ORD-445", 1_500_000);
//
//
//        ScopedValue.where(TAX_RATE, 0.09).run(() -> {
//            try (var scope = new StructuredTaskScope.ShutdownOnFailure<>()) {
//
//                var priceFuture   = scope.fork(() -> calculateTotalPrice(order));
//                var shippingFuture = scope.fork(() -> calculateShippingCost(order));
//
//                scope.join();
//                scope.throwIfFailed();
//
//                double totalPrice = priceFuture.resultNow();
//                double shipping   = shippingFuture.resultNow();
//
//                double finalAmount = totalPrice + shipping;
//
//                System.out.println("Final amount to pay: " + finalAmount);
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//            } catch (ExecutionException e) {
//                throw new RuntimeException(e.getCause());
//            }
//        });
//
//        // out of scope
//        try {
//            TAX_RATE.get();
//        } catch (IllegalStateException e) {
//            System.out.println("unbound");
//        }
//    }
//
//
//    static double calculateTotalPrice(Order order) {
//        double parentTax = TAX_RATE.get();
//        return ScopedValue.where(TAX_RATE, parentTax - 0.01)
//                .call(() -> {
//                    double taxRate = TAX_RATE.get();
//                    double total = order.basePrice * (1 + taxRate);
//                    System.out.printf("[Products] base=%.0f, taxRate=%.2f → total=%.0f (thread=%s)%n",
//                            order.basePrice, taxRate, total, Thread.currentThread().getName());
//                    return total;
//                });
//    }
//
//
//    static double calculateShippingCost(Order order) {
//        double parentTax = TAX_RATE.get();
//        return ScopedValue.where(TAX_RATE, parentTax + 0.02)
//                .call(() -> {
//                    double taxRate = TAX_RATE.get();
//                    double shippingBase = 200_000;
//                    double total = shippingBase * (1 + taxRate);
//                    System.out.printf("[Shipping] base=%.0f, taxRate=%.2f → total=%.0f (thread=%s)%n",
//                            shippingBase, taxRate, total, Thread.currentThread().getName());
//                    return total;
//                });
//    }
//
//    static class Order {
//        final String orderId;
//        final double basePrice;
//
//        Order(String orderId, double basePrice) {
//            this.orderId = orderId;
//            this.basePrice = basePrice;
//        }
//    }
//}