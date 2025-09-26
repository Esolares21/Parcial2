public class EventoBatalla {
    private String actor; // Jugador o CPU
    private Ataque ataque;
    private int danioRealizado;
    private boolean acierto;

    public EventoBatalla(String actor, Ataque ataque, int danioRealizado, boolean acierto) {
        this.actor = actor;
        this.ataque = ataque;
        this.danioRealizado = danioRealizado;
        this.acierto = acierto;
    }


    public String getActor() { return actor; }
    public Ataque getAtaque() { return ataque; }
    public int getDanioRealizado() { return danioRealizado; }
    public boolean isAcierto() { return acierto; }
}