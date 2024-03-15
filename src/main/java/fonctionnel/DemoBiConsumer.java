package fonctionnel;

import java.time.LocalDate;
import java.util.function.BiConsumer;
import java.util.function.ToIntFunction;

public class DemoBiConsumer {
    public static void main(String[] args) {
        final BiConsumer<LocalDate, LocalDate> localDateLocalDateBiConsumer =
                (dateFrom, dateTo) -> System.out.println("From: " + dateFrom + " To: " + dateTo);

        final TriConsumer<LocalDate, LocalDate, String> localDateLocalDateStringTriConsumer =
                (LocalDate dateFrom, LocalDate dateTo, String message) ->
                System.out.println(message + dateFrom.until(dateTo).getYears() + " years");

        localDateLocalDateStringTriConsumer.accept(
                LocalDate.of(1980, 1, 1), LocalDate.now(), "You are ");

        ToIntFunction<String> toIntFunction = x -> Integer.parseInt(x);

    }

    @FunctionalInterface
    public interface TriConsumer<T, U, V> {
        void accept(T t, U u, V v);

    }
}
