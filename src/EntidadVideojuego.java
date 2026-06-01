/**
 * Clase abstracta base para todas las entidades del juego Space Defender.
 *
 * <p>Define la estructura común de cualquier objeto que exista en la cuadrícula 2D:
 * posición (x, y), tamaño (w, h), nombre identificador, puntos de vida y
 * referencia al sprite para una futura interfaz gráfica.</p>
 *
 * <p>Obliga a sus subclases a implementar {@link #actualizar()}, garantizando
 * polimorfismo en el bucle del motor.</p>
 *
 * @author Space Defender Team
 * @version 1.0
 */
public abstract class EntidadVideojuego {

    /** Coordenada horizontal en la cuadrícula. */
    private int x;

    /** Coordenada vertical en la cuadrícula. */
    private int y;

    /** Anchura de la entidad en celdas. */
    private int w;

    /** Altura de la entidad en celdas. */
    private int h;

    /** Identificador legible de la entidad. */
    private String nombre;

    /** Puntos de vida actuales. Cuando llega a 0 la entidad muere. */
    private int vida;

    /** Representación visual para la futura interfaz gráfica. */
    private String sprite;

    /**
     * Construye una entidad con todos sus atributos iniciales.
     *
     * @param nombre  identificador de la entidad
     * @param x       posición horizontal inicial
     * @param y       posición vertical inicial
     * @param w       anchura en celdas
     * @param h       altura en celdas
     * @param vida    puntos de vida iniciales
     * @param sprite  representación visual (para futura GUI)
     */
    public EntidadVideojuego(String nombre, int x, int y, int w, int h, int vida, String sprite) {
        this.nombre = nombre;
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.vida = vida;
        this.sprite = sprite;
    }

    /**
     * Actualiza el estado de la entidad en cada tick del bucle de juego.
     * Cada subclase define su propio comportamiento.
     */
    public abstract void actualizar();

    /**
     * Indica si la entidad sigue activa en el juego.
     *
     * @return {@code true} si la vida es mayor que cero
     */
    public boolean estaVivo() {
        return vida > 0;
    }

    /**
     * Reduce los puntos de vida de la entidad. No permite valores negativos.
     *
     * @param cantidad puntos de daño a aplicar (debe ser positivo)
     */
    public void recibirDanio(int cantidad) {
        vida = Math.max(0, vida - cantidad);
    }

    /**
     * Devuelve la coordenada horizontal actual.
     *
     * @return posición x
     */
    public int getX() { return x; }

    /**
     * Devuelve la coordenada vertical actual.
     *
     * @return posición y
     */
    public int getY() { return y; }

    /**
     * Devuelve la anchura de la entidad.
     *
     * @return anchura en celdas
     */
    public int getW() { return w; }

    /**
     * Devuelve la altura de la entidad.
     *
     * @return altura en celdas
     */
    public int getH() { return h; }

    /**
     * Devuelve el nombre identificador de la entidad.
     *
     * @return nombre de la entidad
     */
    public String getNombre() { return nombre; }

    /**
     * Devuelve los puntos de vida actuales.
     *
     * @return vida actual
     */
    public int getVida() { return vida; }

    /**
     * Devuelve el identificador del sprite.
     *
     * @return string del sprite
     */
    public String getSprite() { return sprite; }

    /**
     * Establece la coordenada horizontal.
     *
     * @param x nueva posición x
     */
    public void setX(int x) { this.x = x; }

    /**
     * Establece la coordenada vertical.
     *
     * @param y nueva posición y
     */
    public void setY(int y) { this.y = y; }

    /**
     * Establece los puntos de vida. No permite valores negativos.
     *
     * @param vida nuevos puntos de vida
     */
    public void setVida(int vida) { this.vida = Math.max(0, vida); }

    /**
     * Representación textual de la entidad para logs de consola.
     *
     * @return string con nombre, posición y vida
     */
    @Override
    public String toString() {
        return "[" + nombre + "] pos=(" + x + "," + y + ") vida=" + vida;
    }
}
