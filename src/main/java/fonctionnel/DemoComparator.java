package fonctionnel;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;

public class DemoComparator {
    public static void main(String[] args) {
        final List<String> list = Arrays.asList("one", "two", "three", "four", "five", "six");
        Function<String, Integer> func = x -> x.length();
        Comparator<String> comparator = Comparator.comparing(String::length).thenComparing(Function.identity());
        list.sort(comparator);
        System.out.println(list);
    }















    public static void main2(String[] args) {
        final List<String> list = Arrays.asList("one", "two", "three", "four", "five", "six");
        Comparator<String> comparator;
        Function<String, Integer> func = x -> x.length();
        ToIntFunction<String> toIntFunction = x -> x.length();
        Function<String, String> func2 = x -> x;
        comparator = Comparator.comparingInt(toIntFunction).thenComparing(func2);
        list.sort(comparator);
        System.out.println(list);
    }
}
