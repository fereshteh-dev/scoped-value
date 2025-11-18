package ScopeValue;

import static java.lang.IO.println;
import static java.lang.ScopedValue.where;

public class Nested {

    private static final ScopedValue<String> X = ScopedValue.newInstance();

    void main() {

        where(X, "outer").run(() -> {
            println(X.get());

            where(X, "inner").run(() -> {
               println(X.get());

            });

            println(X.get());

        });
    }
}