public class GuerreroHumano extends PersonajeJugable {

    private int fuerzaAtaque;

    public GuerreroHumano(double x, double y, int vida, String nombre, int fuerzaAtaque) {
        super(x, y, vida, nombre);
        this.fuerzaAtaque = fuerzaAtaque;
    }

    @Override
    public void dibujar() {
        System.out.println(" Guerrero '" + nombreJugador + "' en (" + x + ", " + y + ")");
    }

    @Override
    public void atacar() {
        System.out.println(nombreJugador + " golpea con su espada. Fuerza: " + fuerzaAtaque);
    }
}
