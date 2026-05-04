import java.util.List;

public class Controlador {

    public void encenderTodos(List<DispositivoInteligente> dispositivos) {
        System.out.println("ENCENDIENDO DISPOSITIVOS");
        for (DispositivoInteligente d : dispositivos) {
            d.encender();
        }
    }

    public void conectarDispositivosWifi(List<Conectable> conectables, String red) {
        System.out.println("CONECTANDO A WiFi: " + red);
        for (Conectable c : conectables) {
            c.conectarWifi(red);
        }
    }

    public void tomarFotos(List<Fotografiable> fotografiables) {
        System.out.println("TOMANDO FOTOS");
        for (Fotografiable f : fotografiables) {
            f.tomarFoto();
        }
    }

}