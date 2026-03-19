package fonctionnel;

import java.util.function.Predicate;

public class DemoPredicate {
    public static void main(String[] args) {
        Predicate<String> startWithA = x -> x.startsWith("a");
        System.out.println(startWithA.test("abc"));  // true

        // start with "a" or "f"
        boolean result = startWithA.or(x -> x.startsWith("f")).test("francois");
        System.out.println(result);

        // !(start with "a" and length is 3)
        boolean result2 = startWithA.and(x -> x.length() == 3).negate().test("abc");
        System.out.println(result2);    // false
        Predicate.not(startWithA).test("abc");
        startWithA.negate();

    }
    @FunctionalInterface
    interface MonInterface {
        void maMethode(String string);
        default void maMethode2() {
            System.out.println("Hello");
        }
        static void maMethode3() {
            System.out.println("Hello");
        }
    }
}
