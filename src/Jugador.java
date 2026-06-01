/**
 * Representa la nave del jugador en Space Defender.
 *
 * <p>El jugador puede moverse en cuatro direcciones y acumula puntos
 * a lo largo de la partida. Hereda coordenadas y vida de
 * {@link EntidadVideojuego}.</p>
 *
 * @author Space Defender Team
 * @version 1.0
 * @see EntidadVideojuego
 */
public class Jugador extends EntidadVideojuego {

    /** Número de celdas que avanza la nave por cada movimiento. */
    private static final int VELOCIDAD = 1;

    /** Puntos de vida con los que comienza el jugador. */
    private static final int VIDA_INICIAL = 100;

    /** Daño que causa el disparo del jugador (reservado para uso futuro). */
    private static final int DANIO_DISPARO = 25;

    /** Puntuación acumulada durante la partida. */
    private int puntos;

    /**
     * Construye el jugador en la posición indicada con vida y puntuación iniciales.
     *
     * @param nombre identificador de la nave
     * @param x      posición horizontal de inicio
     * @param y      posición vertical de inicio
     */
    public Jugador(String nombre, int x, int y) {
        super(nombre, x, y, 1, 1, VIDA_INICIAL, "[N]");
        this.puntos = 0;
    }

    /**
     * Muestra por consola el estado actual del jugador en este tick.
     */
    @Override
    public void actualizar() {
        System.out.println("  >> " + getNombre() + " en posicion (" + getX() + "," + getY() + ") | vida=" + getVida() + " | puntos=" + puntos);
    }

    /**
     * Desplaza la nave una celda en la dirección indicada.
     *
     * @param direccion ARRIBA, ABAJO, IZQUIERDA o DERECHA (insensible a mayúsculas)
     */
    public void mover(String direccion) {
        switch (direccion.toUpperCase()) {
            case "ARRIBA":    setY(getY() - VELOCIDAD); break;
            case "ABAJO":     setY(getY() + VELOCIDAD); break;
            case "IZQUIERDA": setX(getX() - VELOCIDAD); break;
            case "DERECHA":   setX(getX() + VELOCIDAD); break;
            default:
                System.out.println("  [!] Direccion desconocida: " + direccion);
        }
        System.out.println("  >> Jugador se mueve " + direccion + " -> pos=(" + getX() + "," + getY() + ")");
    }

    /**
     * Añade puntos a la puntuación acumulada del jugador.
     *
     * @param cantidad puntos a sumar (debe ser positivo)
     */
    public void sumarPuntos(int cantidad) {
        puntos += cantidad;
    }

    /**
     * Devuelve la puntuación acumulada del jugador.
     *
     * @return puntos totales obtenidos en la partida
     */
    public int getPuntos() { return puntos; }
}
