import java.util.List;

public class Charmander extends Pokemon {
    public Charmander() {
        super(
                "Charmander 🔥",
                "fuego",
                100,
                List.of(
                        new Ataque("Ascuas", "fuego", 20, 0.95),
                        new Ataque("Garra", "normal", 15, 1.0)
                )
        );
    }
}