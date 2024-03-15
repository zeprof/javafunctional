package fonctionnel;

import java.time.LocalDate;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public class Demo2 {
    public static void main(String[] args) {
        BiConsumer<LocalDate, LocalDate> calcAge = (x, y) -> {
            int age = x.until(y).getYears();
            System.out.println("Age: " + age);
        };
        calcAge.accept(LocalDate.of(1980, 1, 1), LocalDate.now());

        BiFunction<LocalDate, LocalDate, Integer> calcAge2 = (x, y) -> x.until(y).getYears();
        System.out.println("Age: " + calcAge2.apply(LocalDate.of(1980, 1, 1), LocalDate.now()));
    }


}
