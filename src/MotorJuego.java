import java.util.ArrayList;
import java.util.List;

/**
 * Cerebro del juego. Controla el estado global y el bucle de actualizacion.
 */
public class MotorJuego {

    public enum EstadoJuego {
        MENU, JUGANDO, PAUSA, GAME_OVER
    }

    private EstadoJuego estado;
    private List<EntidadVideojuego> entidades;
    private Jugador jugador;
    private SistemaPuntuacion sistemaPuntuacion;

    public MotorJuego() {
        this.estado = EstadoJuego.MENU;
        this.entidades = new ArrayList<>();
        this.sistemaPuntuacion = new SistemaPuntuacion();
    }

    // --- Control de estado ---

    public void iniciarPartida(Jugador jugador) {
        this.jugador = jugador;
        this.entidades.clear();
        this.entidades.add(jugador);
        this.estado = EstadoJuego.JUGANDO;
        System.out.println("[MOTOR] Partida iniciada. Estado: " + estado);
    }

    public void pausar() {
        if (estado == EstadoJuego.JUGANDO) {
            estado = EstadoJuego.PAUSA;
            System.out.println("[MOTOR] Juego en pausa.");
        }
    }

    public void reanudar() {
        if (estado == EstadoJuego.PAUSA) {
            estado = EstadoJuego.JUGANDO;
            System.out.println("[MOTOR] Juego reanudado.");
        }
    }

    public void forzarGameOver() {
        estado = EstadoJuego.GAME_OVER;
        System.out.println("[MOTOR] GAME OVER.");
        sistemaPuntuacion.mostrarEstadisticas();
    }

    // --- Gestion de entidades ---

    public void agregarEntidad(EntidadVideojuego entidad) {
        entidades.add(entidad);
        System.out.println("[MOTOR] Entidad anadida: " + entidad.getNombre());
    }

    public void eliminarEntidad(EntidadVideojuego entidad) {
        entidades.remove(entidad);
        System.out.println("[MOTOR] Entidad eliminada: " + entidad.getNombre());
    }

    // --- Bucle de juego ---

    public void actualizar() {
        if (estado != EstadoJuego.JUGANDO) {
            System.out.println("[MOTOR] actualizar() ignorado, estado actual: " + estado);
            return;
        }
        System.out.println("[MOTOR] --- Tick de actualizacion ---");
        for (EntidadVideojuego entidad : new ArrayList<>(entidades)) {
            entidad.actualizar();
        }
        if (sistemaPuntuacion.sinVidas()) {
            forzarGameOver();
        }
    }

    // --- Inputs simulados ---

    public void pulsarBotonAccion() {
        if (estado != EstadoJuego.JUGANDO) return;
        System.out.println("[INPUT] Accion pulsada por el jugador.");
    }

    public void desplazarJugador(String direccion) {
        if (estado != EstadoJuego.JUGANDO || jugador == null) return;
        jugador.mover(direccion);
    }

    public void simularDanioJugador(int cantidad) {
        if (estado != EstadoJuego.JUGANDO || jugador == null) return;
        jugador.recibirDanio(cantidad);
        sistemaPuntuacion.perderVida();
        System.out.println("[INPUT] Jugador recibe danio: -" + cantidad + " | vida=" + jugador.getVida());
        if (!jugador.estaVivo()) {
            forzarGameOver();
        }
    }

    // --- Deteccion de colisiones (AABB) ---

    /**
     * Comprueba si dos entidades se solapan usando Axis-Aligned Bounding Box.
     * Desencadena consecuencias segun el tipo de colision detectada.
     */
    public boolean detectarColision(EntidadVideojuego a, EntidadVideojuego b) {
        boolean colision = a.getX() < b.getX() + b.getW()
                && a.getX() + a.getW() > b.getX()
                && a.getY() < b.getY() + b.getH()
                && a.getY() + a.getH() > b.getY();

        if (colision) {
            System.out.println("[COLISION] " + a.getNombre() + " colisiona con " + b.getNombre());
        }
        return colision;
    }

    /**
     * Revisa todas las colisiones entre el jugador y los enemigos en la escena.
     * Si hay colision: el jugador pierde vida y el enemigo es eliminado.
     */
    public void procesarColisiones() {
        if (estado != EstadoJuego.JUGANDO || jugador == null) return;

        List<EntidadVideojuego> aEliminar = new ArrayList<>();
        for (EntidadVideojuego entidad : new ArrayList<>(entidades)) {
            if (entidad instanceof Enemigo && detectarColision(jugador, entidad)) {
                jugador.recibirDanio(((Enemigo) entidad).getPuntosRecompensa());
                sistemaPuntuacion.perderVida();
                aEliminar.add(entidad);
                System.out.println("[COLISION] Enemigo eliminado. Jugador pierde vida. vida=" + jugador.getVida());
            }
        }
        entidades.removeAll(aEliminar);

        if (!jugador.estaVivo() || sistemaPuntuacion.sinVidas()) {
            forzarGameOver();
        }
    }

    // Getters
    public EstadoJuego getEstado() { return estado; }
    public SistemaPuntuacion getSistemaPuntuacion() { return sistemaPuntuacion; }
    public List<EntidadVideojuego> getEntidades() { return entidades; }
    public Jugador getJugador() { return jugador; }
}
