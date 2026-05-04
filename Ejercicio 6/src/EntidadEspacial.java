public abstract class EntidadEspacial {

    protected double x;
    protected double y;

    public EntidadEspacial(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void actualizarCoordenadas(double nuevaX, double nuevaY) {
        this.x = nuevaX;
        this.y = nuevaY;
        System.out.println(" Posición actualizada a (" + x + ", " + y + ")");
    }

    public abstract void dibujar();

}
