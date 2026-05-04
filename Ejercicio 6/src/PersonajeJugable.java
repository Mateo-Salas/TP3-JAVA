public abstract class PersonajeJugable extends SerVivo{

    protected String nombreJugador;

    public PersonajeJugable(double x, double y, int puntosDeVida, String nombreJugador) {
        super(x, y, puntosDeVida);
        this.nombreJugador = nombreJugador;
    }

    public void interactuarConEntorno() {
        System.out.println(" [JUGABLE] " + nombreJugador + " explora el entorno.");
    }

    public abstract void atacar();

}
