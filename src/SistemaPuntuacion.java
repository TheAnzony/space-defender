/**
 * Gestiona las estadisticas de la partida: puntuacion, vidas y nivel.
 */
public class SistemaPuntuacion {

    private static final int VIDAS_INICIALES = 3;

    private int puntuacion;
    private int vidas;
    private int nivel;

    public SistemaPuntuacion() {
        this.puntuacion = 0;
        this.vidas = VIDAS_INICIALES;
        this.nivel = 1;
    }

    public void sumarPuntos(int puntos) {
        puntuacion += puntos;
        System.out.println("  [+] Puntos obtenidos: +" + puntos + " | Total: " + puntuacion);
    }

    public void perderVida() {
        if (vidas > 0) {
            vidas--;
            System.out.println("  [!] Vida perdida. Vidas restantes: " + vidas);
        }
    }

    public boolean sinVidas() {
        return vidas <= 0;
    }

    public void mostrarEstadisticas() {
        System.out.println("  === ESTADISTICAS === puntuacion=" + puntuacion + " | vidas=" + vidas + " | nivel=" + nivel);
    }

    // Getters
    public int getPuntuacion() { return puntuacion; }
    public int getVidas() { return vidas; }
    public int getNivel() { return nivel; }
    public void setNivel(int nivel) { this.nivel = nivel; }
}
