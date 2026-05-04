public abstract class MonstruoHostil extends SerVivo {

    protected int dañoBase;

    public MonstruoHostil(double x, double y, int puntosDeVida, int dañoBase) {
        super(x, y, puntosDeVida);
        this.dañoBase = dañoBase;
    }

    @Override
    public void interactuarConEntorno() {
        System.out.println(" [HOSTIL] Monstruo acecha. Daño base: " + dañoBase);
    }

    public abstract void atacar();
}
