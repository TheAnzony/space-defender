/**
 * Gestiona las estadísticas de la partida y el guardado rápido de sesión.
 *
 * <p>Almacena puntuación, vidas restantes y nivel actual. Implementa
 * Quick Save y Quick Load exportando e importando el estado como
 * un string con formato {@code QUICKSAVE|clave=valor;...}.</p>
 *
 * @author Space Defender Team
 * @version 1.0
 */
public class SistemaPuntuacion {

    /** Número de vidas con las que comienza cada partida. */
    private static final int VIDAS_INICIALES = 3;

    /** Puntuación acumulada en la sesión actual. */
    private int puntuacion;

    /** Vidas restantes del jugador. */
    private int vidas;

    /** Nivel actual de la partida. */
    private int nivel;

    /**
     * Inicializa el sistema con los valores de partida nueva:
     * puntuación a 0, vidas a {@value #VIDAS_INICIALES} y nivel 1.
     */
    public SistemaPuntuacion() {
        this.puntuacion = 0;
        this.vidas = VIDAS_INICIALES;
        this.nivel = 1;
    }

    /**
     * Suma puntos a la puntuación acumulada e imprime el resultado.
     *
     * @param puntos cantidad de puntos a añadir (debe ser positivo)
     */
    public void sumarPuntos(int puntos) {
        puntuacion += puntos;
        System.out.println("  [+] Puntos obtenidos: +" + puntos + " | Total: " + puntuacion);
    }

    /**
     * Descuenta una vida al jugador si aún le quedan. Imprime las vidas restantes.
     */
    public void perderVida() {
        if (vidas > 0) {
            vidas--;
            System.out.println("  [!] Vida perdida. Vidas restantes: " + vidas);
        }
    }

    /**
     * Indica si el jugador se ha quedado sin vidas.
     *
     * @return {@code true} si las vidas son 0 o menos
     */
    public boolean sinVidas() {
        return vidas <= 0;
    }

    /**
     * Imprime por consola un resumen de las estadísticas actuales.
     */
    public void mostrarEstadisticas() {
        System.out.println("  === ESTADISTICAS === puntuacion=" + puntuacion + " | vidas=" + vidas + " | nivel=" + nivel);
    }

    /**
     * Exporta el estado completo de la sesión a un string con formato
     * {@code QUICKSAVE|jugador=X;x=N;y=N;puntuacion=N;vidas=N;nivel=N}.
     *
     * @param nombreJugador nombre de la nave del jugador
     * @param xJugador      posición horizontal actual del jugador
     * @param yJugador      posición vertical actual del jugador
     * @return string serializado con el estado de la partida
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
     * Restaura puntuación, vidas y nivel desde un string generado por
     * {@link #guardarEstado(String, int, int)}.
     *
     * <p>Si el string no tiene el prefijo {@code QUICKSAVE|}, cancela
     * la operación sin modificar el estado actual.</p>
     *
     * @param datos string de guardado con formato {@code QUICKSAVE|clave=valor;...}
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

    /**
     * Devuelve la puntuación acumulada.
     *
     * @return puntuación actual
     */
    public int getPuntuacion() { return puntuacion; }

    /**
     * Devuelve las vidas restantes.
     *
     * @return vidas actuales
     */
    public int getVidas() { return vidas; }

    /**
     * Devuelve el nivel actual de la partida.
     *
     * @return nivel actual
     */
    public int getNivel() { return nivel; }

    /**
     * Establece el nivel de la partida.
     *
     * @param nivel nuevo nivel
     */
    public void setNivel(int nivel) { this.nivel = nivel; }
}
