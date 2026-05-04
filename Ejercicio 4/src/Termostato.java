public class Termostato extends DispositivoInteligente implements Conectable {

    private double temperatura;

    public Termostato(String nombre, double temperatura) {
        super(nombre);
        this.temperatura = temperatura;
    }

    @Override
    public void encender() {
        System.out.println(" Termostato '" + getNombre() + "' activado. Objetivo: " + temperatura + "°C");
    }

    @Override
    public void conectarWifi(String nombreRed) {
        System.out.println(" Termostato '" + getNombre() + "' conectado a red '" + nombreRed + "'.");
    }
}
