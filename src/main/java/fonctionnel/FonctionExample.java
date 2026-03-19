package fonctionnel;

import java.util.function.BiFunction;
import java.util.function.Function;

public class FonctionExample {
    public static void main(String[] args) {
        Function<String, String> upperFonction = (x) -> {
            x.toUpperCase();
            return x;
        };
        System.out.println(upperFonction.apply("abdou"));
        System.out.println(Algo.Algo1.apply(2,3));
        System.out.println(Algo.Algo2.apply(2,3));

    }
    enum Algo {
        Algo1((x, y) -> x + y),
        Algo2((x, y) -> x - y);

        Algo(BiFunction<Integer, Integer, Integer>  algo) {
            this.function =  algo;
        }
        private BiFunction<Integer, Integer, Integer> function;
        private int apply(int x, int y) {
            return function.apply(x, y);
        }
    }
}
