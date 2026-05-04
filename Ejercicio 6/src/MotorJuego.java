import java.util.List;

public class MotorJuego {

    public void actualizarTodo(List<EntidadEspacial> entidades, double nx, double ny) {
        System.out.println(" ACTUALIZANDO COORDENADAS ");
        for (EntidadEspacial e : entidades) {
            e.dibujar();
            e.actualizarCoordenadas(nx, ny);
        }
    }

    public void calcularSupervivencia(List<SerVivo> seres) {
        System.out.println(" VERIFICANDO SUPERVIVENCIA ");
        for (SerVivo s : seres) {
            s.dibujar();
            s.verificarSupervivencia();
        }
    }

    public void ejecutarAtaques(List<PersonajeJugable> jugables, List<MonstruoHostil> hostiles) {

        System.out.println(" ATAQUES ");

        for (PersonajeJugable p : jugables) {
            p.atacar();
        }

        for (MonstruoHostil h : hostiles) {
            h.atacar();
        }
    }

    public void ejecutarAtaquesMagicos(List<Hechizero> hechiceros) {
        System.out.println(" ATAQUES MÁGICOS ");
        for (Hechizero h : hechiceros) {
            h.lanzarHechizo();
        }
    }

}