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

    // --- Quick Save / Quick Load ---

    /**
     * Exporta el estado actual de la partida a un string con formato clave=valor.
     * Sirve como guardado rapido simulado para persistir o mostrar la sesion.
     */
    public String guardarEstado(String nombreJugador, int xJugador, int yJugador) {
        String guardado = "QUICKSAVE|"
                + "jugador=" + nombreJugador + ";"
                + "x=" + xJugador + ";"
                + "y=" + yJugador + ";"
                + "puntuacion=" + puntuacion + ";"
                + "vidas=" + vidas + ";"
                + "nivel=" + nivel;
        System.out.println("[SAVE] Estado guardado: " + guardado);
        return guardado;
    }

    /**
     * Carga el estado desde un string generado por guardarEstado().
     * Restaura puntuacion, vidas y nivel de la sesion guardada.
     */
    public void cargarEstado(String datos) {
        if (datos == null || !datos.startsWith("QUICKSAVE|")) {
            System.out.println("[LOAD] Formato de guardado invalido.");
            return;
        }
        String[] partes = datos.replace("QUICKSAVE|", "").split(";");
        for (String parte : partes) {
            String[] par = parte.split("=");
            if (par.length < 2) continue;
            switch (par[0]) {
                case "puntuacion": puntuacion = Integer.parseInt(par[1]); break;
                case "vidas":      vidas      = Integer.parseInt(par[1]); break;
                case "nivel":      nivel      = Integer.parseInt(par[1]); break;
            }
        }
        System.out.println("[LOAD] Estado cargado. " + "puntuacion=" + puntuacion + " vidas=" + vidas + " nivel=" + nivel);
    }

    // Getters
    public int getPuntuacion() { return puntuacion; }
    public int getVidas() { return vidas; }
    public int getNivel() { return nivel; }
    public void setNivel(int nivel) { this.nivel = nivel; }
}
