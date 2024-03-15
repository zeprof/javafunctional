package fonctionnel;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Demo1 {
    public static void main(String[] args) {

        // 1. Anonymous class
        final Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Allo");
            }
        };
        new Thread(runnable).start();

        // 2. Lambda
        Runnable runnable2 = () -> System.out.println("Allo2");
        new Thread(runnable2).start();

        // 3. ExecutorService
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        executorService.submit(() -> System.out.println("Allo3"));
    }
}
