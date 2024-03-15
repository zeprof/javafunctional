package fonctionnel;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ClassAnonyme {
    public static void main(String[] args) {
        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello from anonymous inner class");
            }
        };
        r.run();

        final Runnable helloFromLambda = () -> System.out.println("Hello from lambda");
        helloFromLambda.run();

        Supplier<String> supplier = () -> "Hello";
        System.out.println(supplier.get());

        final Consumer<String> stringConsumer = s1 -> System.out.println(s1);
        stringConsumer.accept("Loki, ECOUTE !!!!!");

    }
}
