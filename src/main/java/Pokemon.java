import java.util.List;
import java.util.Map;
import java.util.Random;


public abstract class Pokemon {

    private String nombre;
    private String tipo;
    private int saludActual;
    private int saludMaxima;
    private List<Ataque> ataques;

    // Lambdas
    protected static final Map<String, ReglaDanio> REGLAS_DANO = Map.of(
            "fuego", (tipoAta, tipoDef) -> "planta".equals(tipoDef) ? 2 : 1,  // Fuego x2 a Planta
            "agua", (tipoAta, tipoDef) -> "fuego".equals(tipoDef) ? 2 : 1, // Agua x2 a Fuego
            "planta", (tipoAta, tipoDef) -> "agua".equals(tipoDef) ? 2 : 1, // Planta x2 a Agua
            "eléctrico", (tipoAta, tipoDef) -> 1, // Neutro en este grupo inicial
            "normal", (tipoAta, tipoDef) -> 1 // No tiene ventaja ni desventaja contra los iniciales
    );


    public Pokemon(String nombre, String tipo, int saludMaxima, List<Ataque> ataques) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.saludMaxima = saludMaxima;
        this.saludActual = saludMaxima;
        this.ataques = ataques;
    }


    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getSaludActual() { return saludActual; }
    public int getSaludMaxima() { return saludMaxima; }
    public List<Ataque> getAtaques() { return ataques; }


    public void setSaludActual(int nuevaSalud) {

        this.saludActual = Math.max(0, nuevaSalud);
    }


    public int atacar(Ataque ataqueElegido, Pokemon objetivo) throws AtaqueFallidoExcepcion {
        Random random = new Random();

        // Verificar precisión
        if (random.nextDouble() > ataqueElegido.getPrecision()) {
            throw new AtaqueFallidoExcepcion(this.nombre + " 💨 falló el ataque " + ataqueElegido.getNombre() + "!");
        }

        // ReglaDanio
        ReglaDanio regla = REGLAS_DANO.getOrDefault(ataqueElegido.getTipo(), (a, d) -> 1);
        int multiplicador = regla.calcularDanio(ataqueElegido.getTipo(), objetivo.getTipo());

        // Calcular daño total
        int danio = ataqueElegido.getPotenciaBase() * multiplicador;

        // Aplicar daño
        objetivo.setSaludActual(objetivo.getSaludActual() - danio);

        return danio;
    }
}