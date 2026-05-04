import java.util.List;

public class Facturacion {

    public double gananciasTotales(List<Suscripcion> suscripciones) {

        double total = 0;

        for (Suscripcion s : suscripciones) {
            total += s.calcularCosto();
        }
        return total;
    }


}
