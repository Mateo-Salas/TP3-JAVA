import java.util.List;
import java.util.ArrayList;

void main() {

    CamaraSeguridad camara = new CamaraSeguridad("Cam-Entrada", 12);
    Termostato termostato = new Termostato("Termo-Pieza", 27.5);
    Smartphone smartphone = new Smartphone("iPhone-Mateo", "Apple");

    List<DispositivoInteligente> todos = new ArrayList<>();
    todos.add(camara);
    todos.add(termostato);
    todos.add(smartphone);

    List<Conectable> conectables = new ArrayList<>();
    conectables.add(termostato);
    conectables.add(smartphone);

    List<Fotografiable> fotografiables = new ArrayList<>();
    fotografiables.add(camara);
    fotografiables.add(smartphone);

    Controlador controlador = new Controlador();

    controlador.encenderTodos(todos);
    controlador.conectarDispositivosWifi(conectables, "Wifi-Casa-5G");
    controlador.tomarFotos(fotografiables);
}