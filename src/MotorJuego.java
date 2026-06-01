import java.util.ArrayList;
import java.util.List;

/**
 * Cerebro del motor de juego Space Defender.
 *
 * <p>Controla el ciclo de vida completo de una partida:</p>
 * <ul>
 *   <li>Estado global mediante {@link EstadoJuego}</li>
 *   <li>Colección de entidades activas en la escena</li>
 *   <li>Bucle de actualización {@link #actualizar()}</li>
 *   <li>Detección de colisiones AABB entre entidades</li>
 *   <li>Procesamiento de inputs simulados del jugador</li>
 * </ul>
 *
 * @author Space Defender Team
 * @version 1.0
 * @see EntidadVideojuego
 * @see SistemaPuntuacion
 */
public class MotorJuego {

    /**
     * Estados posibles del motor de juego.
     */
    public enum EstadoJuego {
        /** Pantalla de inicio, sin partida activa. */
        MENU,
        /** Partida en curso. */
        JUGANDO,
        /** Partida detenida temporalmente. */
        PAUSA,
        /** Partida finalizada por muerte del jugador. */
        GAME_OVER
    }

    /** Estado actual del motor. */
    private EstadoJuego estado;

    /** Lista de todas las entidades activas en la escena. */
    private List<EntidadVideojuego> entidades;

    /** Referencia directa al jugador para operaciones de input y colisión. */
    private Jugador jugador;

    /** Sistema de estadísticas asociado a la partida en curso. */
    private SistemaPuntuacion sistemaPuntuacion;

    /**
     * Crea el motor en estado {@link EstadoJuego#MENU} con la escena vacía.
     */
    public MotorJuego() {
        this.estado = EstadoJuego.MENU;
        this.entidades = new ArrayList<>();
        this.sistemaPuntuacion = new SistemaPuntuacion();
    }

    // -------------------------------------------------------------------------
    // Control de estado
    // -------------------------------------------------------------------------

    /**
     * Inicia una nueva partida con el jugador indicado, limpiando la escena
     * y cambiando el estado a {@link EstadoJuego#JUGANDO}.
     *
     * @param jugador entidad del jugador que participará en la partida
     */
    public void iniciarPartida(Jugador jugador) {
        this.jugador = jugador;
        this.entidades.clear();
        this.entidades.add(jugador);
        this.estado = EstadoJuego.JUGANDO;
        System.out.println("[MOTOR] Partida iniciada. Estado: " + estado);
    }

    /**
     * Pausa la partida si está en curso. Ignora la llamada en cualquier otro estado.
     */
    public void pausar() {
        if (estado == EstadoJuego.JUGANDO) {
            estado = EstadoJuego.PAUSA;
            System.out.println("[MOTOR] Juego en pausa.");
        }
    }

    /**
     * Reanuda la partida si estaba pausada. Ignora la llamada en cualquier otro estado.
     */
    public void reanudar() {
        if (estado == EstadoJuego.PAUSA) {
            estado = EstadoJuego.JUGANDO;
            System.out.println("[MOTOR] Juego reanudado.");
        }
    }

    /**
     * Fuerza el fin de partida, cambia el estado a {@link EstadoJuego#GAME_OVER}
     * y muestra las estadísticas finales.
     */
    public void forzarGameOver() {
        estado = EstadoJuego.GAME_OVER;
        System.out.println("[MOTOR] GAME OVER.");
        sistemaPuntuacion.mostrarEstadisticas();
    }

    // -------------------------------------------------------------------------
    // Gestión de entidades
    // -------------------------------------------------------------------------

    /**
     * Añade una entidad a la escena activa.
     *
     * @param entidad entidad a registrar en el motor
     */
    public void agregarEntidad(EntidadVideojuego entidad) {
        entidades.add(entidad);
        System.out.println("[MOTOR] Entidad anadida: " + entidad.getNombre());
    }

    /**
     * Elimina una entidad de la escena activa.
     *
     * @param entidad entidad a eliminar del motor
     */
    public void eliminarEntidad(EntidadVideojuego entidad) {
        entidades.remove(entidad);
        System.out.println("[MOTOR] Entidad eliminada: " + entidad.getNombre());
    }

    // -------------------------------------------------------------------------
    // Bucle de juego
    // -------------------------------------------------------------------------

    /**
     * Ejecuta un tick del bucle de juego: llama a {@code actualizar()} en cada
     * entidad registrada. No hace nada si el estado no es {@link EstadoJuego#JUGANDO}.
     */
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

    // -------------------------------------------------------------------------
    // Detección de colisiones (AABB)
    // -------------------------------------------------------------------------

    /**
     * Comprueba si dos entidades se solapan usando Axis-Aligned Bounding Box (AABB).
     *
     * @param a primera entidad
     * @param b segunda entidad
     * @return {@code true} si los rectángulos de ambas entidades se solapan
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
     * Revisa colisiones entre el jugador y todos los enemigos de la escena.
     *
     * <p>Por cada colisión detectada: el jugador recibe daño, pierde una vida
     * y el enemigo es eliminado de la escena. Si el jugador se queda sin vidas
     * se activa {@link #forzarGameOver()}.</p>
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

    // -------------------------------------------------------------------------
    // Inputs simulados
    // -------------------------------------------------------------------------

    /**
     * Simula la pulsación del botón de acción por parte del jugador.
     * Solo tiene efecto si la partida está en curso.
     */
    public void pulsarBotonAccion() {
        if (estado != EstadoJuego.JUGANDO) return;
        System.out.println("[INPUT] Accion pulsada por el jugador.");
    }

    /**
     * Desplaza la nave del jugador en la dirección indicada.
     * Solo tiene efecto si la partida está en curso.
     *
     * @param direccion ARRIBA, ABAJO, IZQUIERDA o DERECHA
     */
    public void desplazarJugador(String direccion) {
        if (estado != EstadoJuego.JUGANDO || jugador == null) return;
        jugador.mover(direccion);
    }

    /**
     * Simula que el jugador recibe daño externo (p. ej. proyectil enemigo).
     * Si el jugador pierde toda la vida, activa {@link #forzarGameOver()}.
     *
     * @param cantidad puntos de daño a aplicar
     */
    public void simularDanioJugador(int cantidad) {
        if (estado != EstadoJuego.JUGANDO || jugador == null) return;
        jugador.recibirDanio(cantidad);
        sistemaPuntuacion.perderVida();
        System.out.println("[INPUT] Jugador recibe danio: -" + cantidad + " | vida=" + jugador.getVida());
        if (!jugador.estaVivo()) {
            forzarGameOver();
        }
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    /**
     * Devuelve el estado actual del motor.
     *
     * @return estado del juego
     */
    public EstadoJuego getEstado() { return estado; }

    /**
     * Devuelve el sistema de puntuación asociado a la partida.
     *
     * @return sistema de puntuación
     */
    public SistemaPuntuacion getSistemaPuntuacion() { return sistemaPuntuacion; }

    /**
     * Devuelve la lista de entidades activas en la escena.
     *
     * @return lista de entidades
     */
    public List<EntidadVideojuego> getEntidades() { return entidades; }

    /**
     * Devuelve la referencia al jugador activo.
     *
     * @return jugador actual o {@code null} si no hay partida iniciada
     */
    public Jugador getJugador() { return jugador; }
}
