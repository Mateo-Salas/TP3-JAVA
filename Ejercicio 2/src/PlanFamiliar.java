public class PlanFamiliar extends Suscripcion {

    private int perfilExtra;
    private double recargo;

    public PlanFamiliar(String correo, int numeroCliente, double costoBase, int perfilExtra, double recargo) {
        super(correo, numeroCliente, costoBase);
        this.perfilExtra = perfilExtra;
        this.recargo = recargo;
    }

    @Override
    public double calcularCosto() {
        double costo = getCostoBase() + (perfilExtra * recargo);
        return costo;
    }
}
