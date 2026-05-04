import java.util.ArrayList;
import java.util.List;

void main() {

    GuerreroHumano guerrero = new GuerreroHumano(0, 0, 100, "Aragorn", 47);
    MagoElfo mago           = new MagoElfo(3, 1, 80, "Legolas", "Flecha Magica");
    Ogro ogro               = new Ogro(4, 6, 120, 20, "garrote");
    Dragon dragon           = new Dragon(12, 8, 200, 60, 1200);

    List<EntidadEspacial> todasLasEntidades = new ArrayList<>();
    todasLasEntidades.add(guerrero);
    todasLasEntidades.add(mago);
    todasLasEntidades.add(ogro);
    todasLasEntidades.add(dragon);

    List<SerVivo> seresVivos = new ArrayList<>();
    seresVivos.add(guerrero);
    seresVivos.add(mago);
    seresVivos.add(ogro);
    seresVivos.add(dragon);

    List<PersonajeJugable> jugables = new ArrayList<>();
    jugables.add(guerrero);
    jugables.add(mago);

    List<MonstruoHostil> hostiles = new ArrayList<>();
    hostiles.add(ogro);
    hostiles.add(dragon);

    System.out.println(" SIMULANDO DAÑO ");
    guerrero.recibirDaño(30);
    ogro.recibirDaño(243);

    List<Hechizero> hechiceros = new ArrayList<>();
    hechiceros.add(mago);
    hechiceros.add(dragon);

    MotorJuego motor = new MotorJuego();
    motor.actualizarTodo(todasLasEntidades, 5.0, 7.0);
    motor.calcularSupervivencia(seresVivos);
    motor.ejecutarAtaques(jugables, hostiles);
    motor.ejecutarAtaquesMagicos(hechiceros);
}
