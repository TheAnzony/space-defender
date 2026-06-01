/**
 * Clase abstracta base para todas las entidades del juego Space Defender.
 * Almacena posicion, tamanio, estado y representacion visual futura.
 */
public abstract class EntidadVideojuego {

    private int x;
    private int y;
    private int w;
    private int h;
    private String nombre;
    private int vida;
    private String sprite;

    public EntidadVideojuego(String nombre, int x, int y, int w, int h, int vida, String sprite) {
        this.nombre = nombre;
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.vida = vida;
        this.sprite = sprite;
    }

    public abstract void actualizar();

    public boolean estaVivo() {
        return vida > 0;
    }

    public void recibirDanio(int cantidad) {
        vida = Math.max(0, vida - cantidad);
    }

    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getW() { return w; }
    public int getH() { return h; }
    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
    public String getSprite() { return sprite; }

    // Setters
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public void setVida(int vida) { this.vida = Math.max(0, vida); }

    @Override
    public String toString() {
        return "[" + nombre + "] pos=(" + x + "," + y + ") vida=" + vida;
    }
}
