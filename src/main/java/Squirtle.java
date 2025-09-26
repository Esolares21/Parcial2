import java.util.List;

public class Squirtle extends Pokemon {
    public Squirtle() {
        super(
                "Squirtle 💧",
                "agua",
                100,
                List.of(
                        new Ataque("Burbuja", "agua", 20, 0.95),
                        new Ataque("Placaje", "normal", 15, 1.0)
                )
        );
    }
}