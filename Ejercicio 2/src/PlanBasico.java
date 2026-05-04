public class PlanBasico extends Suscripcion {

    public PlanBasico(String correo, int numeroCliente, double costoBase) {
        super(correo, numeroCliente, costoBase);
    }

    @Override
    public double calcularCosto() {
        return getCostoBase();
    }
}
