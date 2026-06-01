/**
 * Clase conductora que simula el bucle de juego y las entradas del usuario por consola.
 * Demuestra las funcionalidades minimas y avanzadas del motor Space Defender.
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
        motor.actualizar();
        motor.reanudar();

        // --- 5. Segundo tick ---
        System.out.println("\n--- [5] SEGUNDO TICK ---");
        motor.actualizar();

        // --- 6. Deteccion de colisiones (funcionalidad avanzada #1) ---
        System.out.println("\n--- [6] DETECCION DE COLISIONES ---");
        Enemigo enemigoColision = new Enemigo("Enemigo-03", 4, 8);
        motor.agregarEntidad(enemigoColision);
        motor.procesarColisiones();

        // --- 7. Quick Save (funcionalidad avanzada #2) ---
        System.out.println("\n--- [7] QUICK SAVE ---");
        String guardado = motor.getSistemaPuntuacion().guardarEstado(
                jugador.getNombre(), jugador.getX(), jugador.getY());

        // Simular carga del estado guardado
        System.out.println("\n--- [8] QUICK LOAD ---");
        SistemaPuntuacion sistemaRecuperado = new SistemaPuntuacion();
        sistemaRecuperado.cargarEstado(guardado);

        // --- 9. Simular danio y game over ---
        System.out.println("\n--- [9] SIMULACION DE DANIO ---");
        motor.simularDanioJugador(10);

        // --- 10. Estadisticas finales ---
        System.out.println("\n--- [10] ESTADISTICAS FINALES ---");
        motor.getSistemaPuntuacion().mostrarEstadisticas();

        System.out.println("\n========================================");
        System.out.println("    Fin de la simulacion completa       ");
        System.out.println("========================================");
    }
}
