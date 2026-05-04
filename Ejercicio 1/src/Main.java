
import java.util.ArrayList;
import java.util.List;

void main() {

List<Vehiculo> flota = new ArrayList<>();

flota.add(new Motocicleta("Kawasaki", "Ninja H2R", 170.0, 998));
flota.add(new Motocicleta("Ducati", "Panigale V4 R", 155.0, 998));
flota.add(new Furgoneta("Mercedes-Benz", "Clase V", 235.0, 750));
flota.add(new Furgoneta("Toyota", "Alphard", 220.0, 700));

System.out.println("Reporte de Flota");

for (Vehiculo v : flota) {
    v.mostarInformacion();
}

}