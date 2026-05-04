public abstract class Suscripcion {

    private String correo;
    private int numeroCliente;
    private double costoBase;

    public Suscripcion(String correo, int numeroCliente, double costoBase) {
        this.correo = correo;
        this.numeroCliente = numeroCliente;
        this.costoBase = costoBase;
    }

    public String getCorreo() {
        return correo;
    }
    public int getNumeroCliente() {
        return numeroCliente;
    }
    public double getCostoBase() {
        return costoBase;
    }

    abstract public double calcularCosto();

    public void mostrarInformacion() {
        System.out.println("Cliente #" + numeroCliente + " | " + correo);
        System.out.println("Costo Mensual: $" + calcularCosto());
    }

}
