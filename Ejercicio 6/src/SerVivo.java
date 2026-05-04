public abstract class SerVivo extends EntidadEspacial {

    protected int puntosDeVida;
    protected int vidaMaxima;

    public SerVivo(double x, double y, int puntosDeVida) {
        super(x, y);
        this.puntosDeVida = puntosDeVida;
        this.vidaMaxima = puntosDeVida;
    }

    public void recibirDaño(int daño) {
        puntosDeVida = Math.max(0, puntosDeVida - daño);
        System.out.println(" Recibió " + daño + " de daño. Vida restante: " + puntosDeVida);
    }

    public boolean estaVivo() {
        return puntosDeVida > 0;
    }

    public void verificarSupervivencia() {
        if (estaVivo()) {
            System.out.println(" Vida: " + puntosDeVida + "/" + vidaMaxima + " [VIVO]");
        } else {
            System.out.println(" Vida: 0/" + vidaMaxima + " [ELIMINADO]");
        }
    }

    public abstract void interactuarConEntorno();
}
