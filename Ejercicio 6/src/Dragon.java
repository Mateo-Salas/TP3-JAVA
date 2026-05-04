public class Dragon extends MonstruoHostil implements Hechizero {

    private int temperaturaLlama;

    public Dragon(double x, double y, int vida, int dañoBase, int temperaturaLlama) {
        super(x, y, vida, dañoBase);
        this.temperaturaLlama = temperaturaLlama;
    }

    @Override
    public void dibujar() {
        System.out.println(" Dragón en (" + x + ", " + y + ")");
    }

    @Override
    public void atacar() {
        System.out.println(" Dragón escupe fuego a " + temperaturaLlama + "°C! Daño: " + dañoBase);
    }

    @Override
    public void lanzarHechizo() {
        System.out.println(" Dragón lanza hechizo de fuego! ");
    }

}
