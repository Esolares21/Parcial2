import java.util.List;

public class Bulbasaur extends Pokemon {
    public Bulbasaur() {
        super(
                "Bulbasaur 🌿",
                "planta",
                100,
                List.of(
                        new Ataque("Hoja Afilada", "planta", 20, 0.95),
                        new Ataque("Drenadoras", "planta", 10, 0.8)
                )
        );
    }
}