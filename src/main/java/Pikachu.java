import java.util.List;

public class Pikachu extends Pokemon {
    public Pikachu() {
        super(
                "Pikachu ⚡",
                "eléctrico",
                90,
                List.of(
                        new Ataque("Impactrueno", "eléctrico", 25, 0.9),
                        new Ataque("Ataque Rápido", "normal", 10, 1.0)
                )
        );
    }
}