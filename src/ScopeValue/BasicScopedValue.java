import static java.lang.IO.println;

private static final ScopedValue<String> USER = ScopedValue.newInstance();

void main() {
    ScopedValue.where(USER, "Java community").run(() -> greet());
}

static void greet() {
    println("Hello, " + USER.get());
}

