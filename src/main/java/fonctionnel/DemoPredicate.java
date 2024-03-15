package fonctionnel;

import java.util.function.Predicate;

public class DemoPredicate {
    public static void main(String[] args) {
        Predicate<String> startWithA = x -> x.startsWith("a");
        System.out.println(startWithA.test("abc"));  // true

        // start with "a" or "m"
        boolean result = startWithA.or(x -> x.startsWith("f")).test("francois");
        System.out.println(result);     // true

        // !(start with "a" and length is 3)
        boolean result2 = startWithA.and(x -> x.length() == 3).negate().test("abc");
        System.out.println(result2);    // false

    }
    @FunctionalInterface
    interface MonInterface {
        void maMethode();
        default void maMethode2() {
            System.out.println("Hello");
        }
        static void maMethode3() {
            System.out.println("Hello");
        }
    }
}
