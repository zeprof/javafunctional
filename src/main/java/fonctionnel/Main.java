package fonctionnel;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello World");
            }
        };
        Thread.sleep(2000);
        new Thread(runnable).start();
    }
}
