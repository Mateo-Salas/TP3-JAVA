public class Smartphone extends DispositivoInteligente implements Fotografiable, Conectable {

    private String marca;

    public Smartphone(String nombre, String marca) {
        super(nombre);
        this.marca = marca;
    }

    @Override
    public void encender() {
        System.out.println(" Smartphone " + marca + " '" + getNombre() + "' encendido.");
    }

    @Override
    public void tomarFoto() {
        System.out.println(" Smartphone " + getNombre() + " tomó una foto ");
    }

    @Override
    public void conectarWifi(String nombreRed) {
        System.out.println("  → Smartphone '" + getNombre() + "' conectado a WiFi '" + nombreRed);
    }

}
