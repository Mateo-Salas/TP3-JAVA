public class Furgoneta extends Vehiculo {

    private double capacidadCarga;

    public Furgoneta(String modelo, String marca, double tarifaBase, double capacidadCarga) {
        super(marca, modelo, tarifaBase);
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public void mostarInformacion() {
        System.out.println("FURGONETA");
        System.out.println("Marca   : " + getMarca());
        System.out.println("Modelo   : " + getModelo());
        System.out.println("Tarifa   : $" + getTarifaBase());
        System.out.println("Cap. de Carga   : " + capacidadCarga + " kg");
    }
}
