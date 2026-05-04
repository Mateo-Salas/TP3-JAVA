public class PlanPremium extends Suscripcion {

    private double cargoExtra;

    public PlanPremium(String correo, int numeroCliente, double costoBase, double cargoExtra) {
        super(correo, numeroCliente, costoBase);
        this.cargoExtra = cargoExtra;
    }

    @Override
    public double calcularCosto() {
        double costo = getCostoBase() + cargoExtra;
        return costo;
    }
}
