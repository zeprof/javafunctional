package fonctionnel;

public class MainAnonymousInnerClass {
    public static void main(String[] args) {
        new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello anonymous inner class");
            }
        }.run();

        final Runnable helloLambda = () -> System.out.println("Hello lambda");
        helloLambda.run();
    }

}
