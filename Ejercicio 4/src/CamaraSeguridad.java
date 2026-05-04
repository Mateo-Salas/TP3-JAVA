public class CamaraSeguridad extends DispositivoInteligente implements Fotografiable {

    private int megapixeles;

    public CamaraSeguridad(String nombre, int megapixeles) {
        super(nombre);
        this.megapixeles = megapixeles;
    }

    @Override
    public void encender() {
        System.out.println(" Cámara '" + getNombre() + "' Encendiendo camara...");
    }

    @Override
    public void tomarFoto() {
        System.out.println(" Cámara '" + getNombre() + "' capturó imagen a " + megapixeles + " MP.");
    }

}