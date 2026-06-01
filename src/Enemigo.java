/**
 * Representa una nave enemiga en Space Defender.
 *
 * <p>El enemigo avanza automáticamente una celda hacia abajo en cada tick
 * del bucle de juego, simulando el avance de la amenaza espacial.
 * Al ser eliminado por colisión, otorga puntos al sistema.</p>
 *
 * @author Space Defender Team
 * @version 1.0
 * @see EntidadVideojuego
 */
public class Enemigo extends EntidadVideojuego {

    /** Número de celdas que avanza el enemigo hacia abajo por tick. */
    private static final int VELOCIDAD = 1;

    /** Puntos de vida iniciales del enemigo. */
    private static final int VIDA_INICIAL = 50;

    /** Puntos que otorga al jugador al ser eliminado. */
    private static final int PUNTOS_RECOMPENSA = 10;

    /**
     * Construye un enemigo en la posición indicada con vida inicial estándar.
     *
     * @param nombre identificador del enemigo
     * @param x      posición horizontal de aparición
     * @param y      posición vertical de aparición (normalmente fila 0)
     */
    public Enemigo(String nombre, int x, int y) {
        super(nombre, x, y, 1, 1, VIDA_INICIAL, "[E]");
    }

    /**
     * Avanza el enemigo una celda hacia abajo e imprime su nueva posición.
     */
    @Override
    public void actualizar() {
        setY(getY() + VELOCIDAD);
        System.out.println("  >> " + getNombre() + " avanza -> pos=(" + getX() + "," + getY() + ") | vida=" + getVida());
    }

    /**
     * Devuelve los puntos que otorga este enemigo al ser destruido.
     *
     * @return puntos de recompensa
     */
    public int getPuntosRecompensa() {
        return PUNTOS_RECOMPENSA;
    }
}
