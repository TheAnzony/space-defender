/**
 * Clase conductora que simula el bucle de juego y las entradas del usuario por consola.
 * Demuestra las funcionalidades minimas del motor Space Defender.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    SPACE DEFENDER - Motor de Juego     ");
        System.out.println("========================================\n");

        MotorJuego motor = new MotorJuego();

        // --- 1. Iniciar partida ---
        System.out.println("--- [1] INICIANDO PARTIDA ---");
        Jugador jugador = new Jugador("Nave-Alpha", 5, 9);
        motor.iniciarPartida(jugador);

        // Generar enemigos iniciales
        Enemigo enemigo1 = new Enemigo("Enemigo-01", 2, 0);
        Enemigo enemigo2 = new Enemigo("Enemigo-02", 6, 0);
        motor.agregarEntidad(enemigo1);
        motor.agregarEntidad(enemigo2);

        // --- 2. Simular inputs del jugador ---
        System.out.println("\n--- [2] SIMULACION DE INPUTS ---");
        motor.desplazarJugador("ARRIBA");
        motor.desplazarJugador("IZQUIERDA");
        motor.pulsarBotonAccion();

        // --- 3. Tick del bucle de juego ---
        System.out.println("\n--- [3] TICK DEL BUCLE DE JUEGO ---");
        motor.actualizar();

        // --- 4. Pausar y reanudar ---
        System.out.println("\n--- [4] PAUSA Y REANUDACION ---");
        motor.pausar();
        motor.actualizar(); // debe ignorarse en pausa
        motor.reanudar();

        // --- 5. Otro tick y eliminar entidad ---
        System.out.println("\n--- [5] SEGUNDO TICK Y ELIMINACION DE ENTIDAD ---");
        motor.actualizar();
        motor.eliminarEntidad(enemigo2);

        // --- 6. Simular danio al jugador ---
        System.out.println("\n--- [6] SIMULACION DE DANIO ---");
        motor.simularDanioJugador(10);

        System.out.println("\n--- [7] ESTADISTICAS FINALES ---");
        motor.getSistemaPuntuacion().mostrarEstadisticas();

        System.out.println("\n========================================");
        System.out.println("    Fin de la simulacion basica         ");
        System.out.println("========================================");
    }
}
