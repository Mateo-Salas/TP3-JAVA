import java.util.List;
import java.util.ArrayList;

void main() {

    List<Suscripcion> suscripciones = new ArrayList<>();

    suscripciones.add(new PlanBasico("Mili@gmail.com", 1, 10.0));
    suscripciones.add(new PlanFamiliar("Dante@gmail.com", 2, 10.0, 3, 2.0));
    suscripciones.add(new PlanPremium("Mateo@gmail.com", 3, 10, 8.0));

    System.out.println("SUSCRIPCIONES");

    for (Suscripcion s : suscripciones) {
        s.mostrarInformacion();
    }

    Facturacion motor = new Facturacion();
    double ganancias = motor.gananciasTotales(suscripciones);

    System.out.println("Ganancias Totales del Mes: " + ganancias);
    
}