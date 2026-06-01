/**
 * Representa la nave del jugador en Space Defender.
 * Puede moverse en las cuatro direcciones y disparar.
 */
public class Jugador extends EntidadVideojuego {

    private static final int VELOCIDAD = 1;
    private static final int VIDA_INICIAL = 100;
    private static final int DANIO_DISPARO = 25;

    private int puntos;

    public Jugador(String nombre, int x, int y) {
        super(nombre, x, y, 1, 1, VIDA_INICIAL, "[N]");
        this.puntos = 0;
    }

    @Override
    public void actualizar() {
        System.out.println("  >> " + getNombre() + " en posicion (" + getX() + "," + getY() + ") | vida=" + getVida() + " | puntos=" + puntos);
    }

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

    public void sumarPuntos(int cantidad) {
        puntos += cantidad;
    }

    public int getPuntos() { return puntos; }
}
