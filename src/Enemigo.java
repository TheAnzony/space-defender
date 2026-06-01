/**
 * Representa una nave enemiga en Space Defender.
 * Se desplaza automaticamente hacia abajo en cada actualizacion.
 */
public class Enemigo extends EntidadVideojuego {

    private static final int VELOCIDAD = 1;
    private static final int VIDA_INICIAL = 50;
    private static final int PUNTOS_RECOMPENSA = 10;

    public Enemigo(String nombre, int x, int y) {
        super(nombre, x, y, 1, 1, VIDA_INICIAL, "[E]");
    }

    @Override
    public void actualizar() {
        setY(getY() + VELOCIDAD);
        System.out.println("  >> " + getNombre() + " avanza -> pos=(" + getX() + "," + getY() + ") | vida=" + getVida());
    }

    public int getPuntosRecompensa() {
        return PUNTOS_RECOMPENSA;
    }
}
