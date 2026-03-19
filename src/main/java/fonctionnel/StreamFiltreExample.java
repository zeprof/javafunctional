package fonctionnel;

import java.util.stream.Stream;

public class StreamFiltreExample {
    public static void main(String[] args) {
        Stream.of("abdou", "mohamed", "ali", "mohamed", "mohamed", "ali", "ali", "ali")
                .filter(x -> x.equals("ali"))
                .map(x -> x.length())
                .forEach(System.out::println);
    }
}
