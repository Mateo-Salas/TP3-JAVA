public class Ogro extends MonstruoHostil {

    private String arma;

    public Ogro(double x, double y, int vida, int dañoBase, String arma) {
        super(x, y, vida, dañoBase);
        this.arma = arma;
    }

    @Override
    public void dibujar() {
        System.out.println(" Ogro en (" + x + ", " + y + ")");
    }

    @Override
    public void atacar() {
        System.out.println(" Ogro ataca con su " + arma + ". Daño: " + dañoBase);
    }
}
