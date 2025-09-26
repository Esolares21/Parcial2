import java.util.List;

public class Jigglypuff extends Pokemon {
    public Jigglypuff() {
        super(
                "Jigglypuff 🎶",
                "normal",
                110,
                List.of(
                        new Ataque("Canto", "normal", 25, 0.5), // Baja precisión, no hace daño
                        new Ataque("Doble Filo", "normal", 30, 0.9)
                )
        );
    }
}