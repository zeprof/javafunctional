package fonctionnel;

import java.util.List;
import java.util.Optional;

public class DemoStream {
    public static void main(String[] args) {
        final List<String[]> etudiants = List.of(new String[]{"Samir", "Massi"}, new String[]{"Medi", "Manolo", "Jeremie", "Nicolas"});
        etudiants.stream()
                .flatMap(x -> List.of(x).stream())
                .map(s -> s.length())
                .filter(s -> s > 3)


                .forEach((x) -> System.out.println(x));

        Optional<String> first = etudiants.stream()
                .flatMap(x -> List.of(x).stream())
                .filter(s -> s.length() > 3)
                .findFirst();


        Optional.ofNullable(null);
    }
}
