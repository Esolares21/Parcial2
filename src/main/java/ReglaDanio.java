@FunctionalInterface
public interface ReglaDanio {
    // Recibe el tipo del atacante y el tipo del defensor
    int calcularDanio(String tipoAtacante, String tipoDefensor);
}