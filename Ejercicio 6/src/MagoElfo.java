public class MagoElfo extends PersonajeJugable implements Hechizero {

    private String hechizoPrincipal;

    public MagoElfo(double x, double y, int vida, String nombre, String hechizoPrincipal) {
        super(x, y, vida, nombre);
        this.hechizoPrincipal = hechizoPrincipal;
    }

    @Override
    public void dibujar() {
        System.out.println(" Mago Elfo '" + nombreJugador + "' en (" + x + ", " + y + ")");
    }

    @Override
    public void atacar() {
        System.out.println(nombreJugador + " lanza una Bola de Fuego.");
    }

    @Override
    public void lanzarHechizo() {
        System.out.println(nombreJugador + " lanza: " + hechizoPrincipal);
    }
}

