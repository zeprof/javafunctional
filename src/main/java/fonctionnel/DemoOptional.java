package fonctionnel;

import java.util.List;
import java.util.Optional;

public class DemoOptional {
    public static void main(String[] args) {

        final List<String[]> etudiants = List.of(new String[]{"Samir", "Massi"}, new String[]{"Medi", "Manolo", "Jeremie", "Nicolas"});

        Optional<String> first = etudiants.stream()
                .flatMap(x -> List.of(x).stream())
                .filter(s -> s.length() > 3)
                .findFirst();

        Optional.ofNullable(null);

    }

}
