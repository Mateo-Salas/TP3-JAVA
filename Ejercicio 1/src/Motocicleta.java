public class Motocicleta extends Vehiculo {

    private int cilindrada;

    public Motocicleta(String marca, String modelo, double tarifaBase, int cilindrada) {
        super(marca, modelo, tarifaBase);
        this.cilindrada = cilindrada;
    }

    @Override
    public void mostarInformacion() {
        System.out.println("Marca   : " + getMarca());
        System.out.println("Modelo   : " + getModelo());
        System.out.println("Tarifa   : $" + getTarifaBase());
        System.out.println("Cilindrada   : " + cilindrada + " cc");
    }
}
