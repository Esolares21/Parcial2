
public class Ataque {

    private String nombre;
    private String tipo; // fuego, agua, planta, eléctrico
    private int potenciaBase;
    private double precision; // probabilidad de acertar (0.0 a 1.0)


    public Ataque(String nombre, String tipo, int potenciaBase, double precision) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.potenciaBase = potenciaBase;
        this.precision = precision;
    }

    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getPotenciaBase() { return potenciaBase; }
    public double getPrecision() { return precision; }

}