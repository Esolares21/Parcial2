import java.util.*;
import java.util.stream.Collectors;

public class Batalla {
    private Pokemon jugador;
    private Pokemon cpu;
    private Scanner escaner;
    // Historial
    private List<EventoBatalla> historialEventos;

    public Batalla() {
        this.escaner = new Scanner(System.in);
        this.historialEventos = new ArrayList<>();
    }

    public void iniciar() {

        System.out.println("🌟 ¡Bienvenido/a al Minijuego Pokémon! 🌟");
        System.out.print("Introduce tu nombre de Entrenador/a: ");
        String nombreJugador = escaner.nextLine();
        System.out.println("\n👋 ¡Hola, " + nombreJugador + "!");

        // Selección de Pokémon
        seleccionarPokemon();

        System.out.println("\n⚔️ ¡La batalla comienza entre " + jugador.getNombre() + " y " + cpu.getNombre() + "!");

        // Batalla por Turnos
        while (jugador.getSaludActual() > 0 && cpu.getSaludActual() > 0) {
            turnoJugador();
            if (cpu.getSaludActual() <= 0) break; // Si CPU cae, termina

            turnoCPU();
        }

        // Resultado y Resumen
        mostrarResultado();
        mostrarResumenEstadisticas();
    }

    private void seleccionarPokemon() {

        Map<Integer, Pokemon> opciones = new LinkedHashMap<>();
        opciones.put(1, new Charmander());
        opciones.put(2, new Squirtle());
        opciones.put(3, new Bulbasaur());
        opciones.put(4, new Pikachu());
        opciones.put(5, new Jigglypuff()); // Ahora saldrá de último si se insertó de último

        System.out.println("\nElige tu Pokémon inicial (ingresa el número):");

        opciones.forEach((k, v) -> System.out.println("  " + k + ". " + v.getNombre()));

        int eleccion;
        while (true) {
            System.out.print("Tu elección ➡️: ");
            try {
                eleccion = escaner.nextInt();
                escaner.nextLine();


                if (eleccion < 1 || eleccion > opciones.size()) {
                    throw new EleccionInvalidaExcepcion("❌ Lo siento 😥. Elige un número entre 1 y 5.");
                }
                jugador = opciones.get(eleccion);

                // CPU elige al azar otro distinto
                List<Integer> keys = new ArrayList<>(opciones.keySet());
                keys.remove((Integer) eleccion);
                Collections.shuffle(keys);
                cpu = opciones.get(keys.get(0));
                break;

            } catch (InputMismatchException e) {
                System.out.println("❌ Lo siento 😥. Debes ingresar un número.");
                escaner.nextLine();
            } catch (EleccionInvalidaExcepcion e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("✅ Has elegido a " + jugador.getNombre() + ".");
        System.out.println("🆚 Tu oponente es " + cpu.getNombre() + ".");
    }

    private void mostrarEstado() {
        System.out.println("\n---------- Estado Actual (HP) ----------");
        System.out.println("👤 " + jugador.getNombre() + ": HP " + jugador.getSaludActual() + "/" + jugador.getSaludMaxima());
        System.out.println("🤖 " + cpu.getNombre() + ": HP " + cpu.getSaludActual() + "/" + cpu.getSaludMaxima());
        System.out.println("------------------------------------");
    }

    private void turnoJugador() {
        mostrarEstado();
        List<Ataque> ataques = jugador.getAtaques();

        // Mostrar ataques
        System.out.println("Elige tu ataque (ordenados por Potencia):");
        ataques.stream()
                .sorted(Comparator.comparing(Ataque::getPotenciaBase).reversed()) // Stream para ordenar
                .forEach(ataque -> System.out.printf("  %d. %s (Tipo: %s, Pot: %d, Prec: %.0f%%)\n",
                        ataques.indexOf(ataque) + 1, ataque.getNombre(), ataque.getTipo(), ataque.getPotenciaBase(), ataque.getPrecision() * 100));

        Ataque ataqueElegido = null;
        while (true) {
            System.out.print("Tu ataque 🥊: ");
            try {
                int eleccion = escaner.nextInt();
                escaner.nextLine();
                if (eleccion < 1 || eleccion > ataques.size()) {
                    throw new EleccionInvalidaExcepcion("❌ Lo siento 😥. Elige el número de un ataque.");
                }
                ataqueElegido = ataques.get(eleccion - 1);
                break;
            } catch (InputMismatchException e) {
                System.out.println("❌ Lo siento 😥. Debes ingresar un número.");
                escaner.nextLine();
            } catch (EleccionInvalidaExcepcion e) {
                System.out.println(e.getMessage());
            }
        }

        ejecutarAtaque(jugador, cpu, ataqueElegido, "Jugador");
    }

    private void turnoCPU() {
        if (cpu.getSaludActual() <= 0) return;

        Ataque ataqueElegido = cpu.getAtaques().stream()
                .max(Comparator.comparing(Ataque::getPrecision)) // Stream para encontrar el máximo
                .orElse(cpu.getAtaques().get(0));

        System.out.println("\n🤖 " + cpu.getNombre() + " usa " + ataqueElegido.getNombre() + "...");
        ejecutarAtaque(cpu, jugador, ataqueElegido, "CPU");
    }

    private void ejecutarAtaque(Pokemon atacante, Pokemon defensor, Ataque ataque, String actor) {
        int danio = 0;
        boolean acierto = true;
        try {
            // Ejecución del ataque (puede lanzar la excepción de fallo)
            danio = atacante.atacar(ataque, defensor);
            System.out.println("✨ " + atacante.getNombre() + " impacta con " + ataque.getNombre() + " e inflige " + danio + " de daño a " + defensor.getNombre() + ".");

            // Mostrar efectividad
            ReglaDanio regla = Pokemon.REGLAS_DANO.getOrDefault(ataque.getTipo(), (a, d) -> 1);
            int mult = regla.calcularDanio(ataque.getTipo(), defensor.getTipo());
            if (mult == 2) {
                System.out.println("💥 ¡Es super efectivo!");
            }

        } catch (AtaqueFallidoExcepcion e) {
            System.out.println("💔 " + e.getMessage());
            acierto = false;
        }

        // Registrar el evento en el historial
        historialEventos.add(new EventoBatalla(actor, ataque, danio, acierto));

        // Muestra el HP restante
        System.out.println("✅ " + defensor.getNombre() + " se queda con " + defensor.getSaludActual() + " HP.");
    }

    private void mostrarResultado() {
        System.out.println("\n\n=========== 🏆 FIN DE LA BATALLA 🏆 ==========");
        if (jugador.getSaludActual() > 0 && cpu.getSaludActual() > 0) {
            System.out.println("Parece que ha sido un empate, ambos Pokémon siguen de pie. 🤔");
        } else if (jugador.getSaludActual() > 0) {
            System.out.println("🎉 ¡Felicidades! ¡Has ganado la batalla con tu " + jugador.getNombre() + "!");
        } else {
            System.out.println("😔 ¡Oh no! " + cpu.getNombre() + " ha derrotado a tu " + jugador.getNombre() + ". ¡Más suerte la próxima!");
        }
    }


    // Cálculo de Estadísticas con STREAMS
    private void mostrarResumenEstadisticas() {
        System.out.println("\n========== 📊 RESUMEN DE LA BATALLA 📊 ==========");

        mostrarEstadisticasActor("Jugador", jugador.getNombre());
        mostrarEstadisticasActor("CPU", cpu.getNombre());
    }

    private void mostrarEstadisticasActor(String actor, String nombrePokemon) {
        System.out.println("\n---------- Estadísticas de " + nombrePokemon + " (" + actor + ") ----------");

        // Stream 1: Filtrar eventos del actor
        List<EventoBatalla> eventosActor = historialEventos.stream()
                .filter(e -> actor.equals(e.getActor()))
                .collect(Collectors.toList());

        // Conteo de eventos por actor
        long conteoTotal = eventosActor.size();
        System.out.println("   ➡️ Conteo de eventos por actor: " + conteoTotal);

        // Total de fallos
        long totalFallos = eventosActor.stream()
                .filter(e -> !e.isAcierto())
                .count();
        System.out.println("   ➡️ Total de fallos: " + totalFallos);

        // Promedio de daño realizado
        double promedioDanio = eventosActor.stream()
                .mapToInt(EventoBatalla::getDanioRealizado)
                .average()
                .orElse(0.0);
        System.out.printf("   ➡️ Promedio de daño: %.2f\n", promedioDanio);

        // Top 3 golpes más fuertes
        String topGolpes = eventosActor.stream()
                .filter(EventoBatalla::isAcierto) // Solo golpes que acertaron
                .sorted(Comparator.comparing(EventoBatalla::getDanioRealizado).reversed()) // Ordenar de mayor a menor
                .limit(3) // Tomar los 3 primeros
                .map(e -> String.format("%s (%d HP)", e.getAtaque().getNombre(), e.getDanioRealizado()))
                .collect(Collectors.joining(", ")); // Juntar en un solo String

        System.out.println("   ➡️ Top 3 golpes más fuertes: " + (topGolpes.isEmpty() ? "Ninguno" : topGolpes));
    }
}