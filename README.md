# Space Defender — Motor de Juego 2D

## 1. Título y Temática Elegida

**Space Defender** es un motor básico para un videojuego de naves espaciales en cuadrícula 2D. El jugador pilota una nave que se desplaza por coordenadas (x, y) mientras esquiva y destruye naves enemigas que avanzan automáticamente hacia su posición. El proyecto implementa exclusivamente la lógica interna de control sin interfaz gráfica; toda la simulación se vuelca por consola.

---

## 2. Arquitectura del Software

El diseño sigue el patrón de **separación de responsabilidades**: cada clase tiene un rol único y bien definido, evitando dependencias circulares.

| Clase | Tipo | Responsabilidad |
|---|---|---|
| `EntidadVideojuego` | Abstracta | Base común de todos los elementos del juego: coordenadas (x, y, w, h), vida y sprite. |
| `Jugador` | Concreta (hereda) | Entidad controlada por el usuario. Gestiona movimiento y puntuación propia. |
| `Enemigo` | Concreta (hereda) | Entidad autónoma que avanza una celda por tick. Otorga puntos al ser eliminada. |
| `MotorJuego` | Concreta | Cerebro del sistema. Controla el estado (MENU/JUGANDO/PAUSA/GAME\_OVER), el bucle `actualizar()`, la gestión de entidades y la detección de colisiones. |
| `SistemaPuntuacion` | Concreta | Almacena puntuación, vidas y nivel. Implementa Quick Save/Load en formato texto. |
| `Main` | Conductora | Simula el flujo completo por consola: inputs, ticks, colisiones y guardado. |

**Justificación de herencia:** `EntidadVideojuego` es abstracta porque nunca se instancia sola; obliga a sus subclases a implementar `actualizar()`, garantizando polimorfismo en el bucle del motor.

---

## 3. Diagrama de Clases UML

```plantuml
@startuml
skinparam classAttributeIconSize 0
skinparam style strictuml

abstract class EntidadVideojuego {
  - x : int
  - y : int
  - w : int
  - h : int
  - nombre : String
  - vida : int
  - sprite : String
  + EntidadVideojuego(nombre, x, y, w, h, vida, sprite)
  + {abstract} actualizar() : void
  + estaVivo() : boolean
  + recibirDanio(cantidad : int) : void
  + getX() : int
  + getY() : int
  + getW() : int
  + getH() : int
  + getNombre() : String
  + getVida() : int
  + getSprite() : String
  + setX(x : int) : void
  + setY(y : int) : void
  + setVida(vida : int) : void
}

class Jugador {
  - {static} VELOCIDAD : int
  - {static} VIDA_INICIAL : int
  - {static} DANIO_DISPARO : int
  - puntos : int
  + Jugador(nombre, x, y)
  + actualizar() : void
  + mover(direccion : String) : void
  + sumarPuntos(cantidad : int) : void
  + getPuntos() : int
}

class Enemigo {
  - {static} VELOCIDAD : int
  - {static} VIDA_INICIAL : int
  - {static} PUNTOS_RECOMPENSA : int
  + Enemigo(nombre, x, y)
  + actualizar() : void
  + getPuntosRecompensa() : int
}

class MotorJuego {
  - estado : EstadoJuego
  - entidades : List<EntidadVideojuego>
  - jugador : Jugador
  - sistemaPuntuacion : SistemaPuntuacion
  + MotorJuego()
  + iniciarPartida(jugador : Jugador) : void
  + pausar() : void
  + reanudar() : void
  + forzarGameOver() : void
  + agregarEntidad(entidad : EntidadVideojuego) : void
  + eliminarEntidad(entidad : EntidadVideojuego) : void
  + actualizar() : void
  + detectarColision(a : EntidadVideojuego, b : EntidadVideojuego) : boolean
  + procesarColisiones() : void
  + pulsarBotonAccion() : void
  + desplazarJugador(direccion : String) : void
  + simularDanioJugador(cantidad : int) : void
  + getEstado() : EstadoJuego
  + getSistemaPuntuacion() : SistemaPuntuacion
  + getEntidades() : List
  + getJugador() : Jugador
}

enum EstadoJuego {
  MENU
  JUGANDO
  PAUSA
  GAME_OVER
}

class SistemaPuntuacion {
  - {static} VIDAS_INICIALES : int
  - puntuacion : int
  - vidas : int
  - nivel : int
  + SistemaPuntuacion()
  + sumarPuntos(puntos : int) : void
  + perderVida() : void
  + sinVidas() : boolean
  + mostrarEstadisticas() : void
  + guardarEstado(nombreJugador, x, y : int) : String
  + cargarEstado(datos : String) : void
  + getPuntuacion() : int
  + getVidas() : int
  + getNivel() : int
  + setNivel(nivel : int) : void
}

class Main {
  + {static} main(args : String[]) : void
}

EntidadVideojuego <|-- Jugador
EntidadVideojuego <|-- Enemigo
MotorJuego "1" *-- "0..*" EntidadVideojuego : gestiona
MotorJuego "1" *-- "1" SistemaPuntuacion : posee
MotorJuego "1" o-- "0..1" Jugador : referencia
MotorJuego +-- EstadoJuego
Main ..> MotorJuego : usa
Main ..> Jugador : crea
Main ..> Enemigo : crea

@enduml
```

---

## 4. Diagrama de Casos de Uso UML

```plantuml
@startuml
skinparam style strictuml
left to right direction

actor Jugador as J

rectangle "Space Defender - Motor de Juego" {
  usecase "CU-01\nIniciar Partida" as CU01
  usecase "CU-02\nMover Nave" as CU02
  usecase "CU-03\nPausar / Reanudar" as CU03
  usecase "CU-04\nDetectar Colision" as CU04
  usecase "CU-05\nGuardar Partida\n(Quick Save)" as CU05
  usecase "CU-06\nCargar Partida\n(Quick Load)" as CU06
  usecase "CU-07\nConsultar\nEstadisticas" as CU07
}

J --> CU01
J --> CU02
J --> CU03
J --> CU04
J --> CU05
J --> CU06
J --> CU07

CU02 ..> CU04 : <<include>>
CU01 ..> CU07 : <<include>>

@enduml
```

---

## 5. Especificación de Casos de Uso

### CU-01: Iniciar Partida

| Campo | Descripción |
|---|---|
| **Nombre** | CU-01 Iniciar Partida |
| **Objetivo** | El jugador inicia una nueva sesión de juego, creando su nave y los enemigos iniciales en el tablero. |
| **Actor Principal** | Jugador |
| **Precondiciones** | El motor se encuentra en estado `MENU`. No existe ninguna partida activa en curso. |
| **Flujo Principal** | 1. El jugador solicita iniciar partida. 2. El sistema crea un objeto `Jugador` en la posición de origen (5, 9). 3. El motor cambia su estado a `JUGANDO`. 4. El sistema genera dos enemigos en la fila superior del tablero. 5. El motor registra todas las entidades en su lista interna. 6. El sistema imprime confirmación por consola. |
| **Flujos Alternativos** | 2a. Si ya hay una partida en curso (estado `JUGANDO`), el motor la resetea antes de iniciar la nueva. |
| **Postcondiciones** | El motor está en estado `JUGANDO`, la lista de entidades contiene al jugador y los enemigos, y el `SistemaPuntuacion` está reiniciado. |
| **Reglas de Negocio** | No se puede iniciar partida si el estado es `PAUSA`. El jugador siempre empieza con `VIDAS_INICIALES = 3` y `puntuacion = 0`. |

---

### CU-05: Guardar Partida (Quick Save)

| Campo | Descripción |
|---|---|
| **Nombre** | CU-05 Guardar Partida (Quick Save) |
| **Objetivo** | El jugador exporta el estado actual de la sesión a un string persistible para poder recuperarlo posteriormente. |
| **Actor Principal** | Jugador |
| **Precondiciones** | El motor se encuentra en estado `JUGANDO`. El objeto `Jugador` y el `SistemaPuntuacion` tienen datos válidos. |
| **Flujo Principal** | 1. El jugador solicita guardar la partida. 2. El sistema recupera nombre, posición (x, y) del jugador. 3. El `SistemaPuntuacion` serializa puntuacion, vidas y nivel. 4. Se construye un string con formato `QUICKSAVE|clave=valor;...`. 5. El string resultante se imprime por consola y queda disponible para su almacenamiento. |
| **Flujos Alternativos** | 5a. Si el string de carga no tiene el prefijo `QUICKSAVE|`, el sistema imprime un error y cancela la operación sin modificar el estado. |
| **Postcondiciones** | Se ha generado un string con el estado completo de la sesión. El estado del motor no se ve modificado. |
| **Reglas de Negocio** | El formato de guardado es `QUICKSAVE|jugador=X;x=N;y=N;puntuacion=N;vidas=N;nivel=N`. No se puede guardar si el motor está en `GAME_OVER`. |

---

## 6. Instrucciones de Ejecución

```bash
# Compilar
cd src
javac *.java

# Ejecutar
java Main
```

---

## 7. Bitácora del Uso de Inteligencia Artificial

### Herramienta utilizada
**Claude (Anthropic — claude-sonnet-4-6)**, actuando como desarrollador principal y arquitecto del proyecto bajo supervisión directa del alumno.

### Rol asignado
La IA tomó el rol de **cabecilla del proyecto**: propuso la temática, diseñó la arquitectura de clases, implementó el código Java, gestionó el flujo Git (ramas, commits, merges) y redactó la documentación UML. El alumno supervisó cada paso, validó decisiones y corrigió el enfoque cuando fue necesario.

### Muestra de Prompts

**Prompt 1 — Arranque del proyecto:**
> *"Vas a ser el cabecilla del proyecto, deberás decidir qué temática usar para este proyecto. Quiero que sea lo más simple posible cumpliendo con los requisitos mínimos y los avanzados. No necesito algo profesional tan solo funcional ya que lo importante en el desarrollo de esta tarea será cómo creamos el proyecto, más que el propio código."*

**Prompt 2 — Restricciones de commits:**
> *"Intenta hacer los commits en español"* / *"Tanto las descripciones y los commits quiero que sean en español"* / *"Los prefijos quiero que sigan usándose los conventional commits"*

Con estos dos intercambios la IA ajustó su estrategia: mantuvo los prefijos estándar de Conventional Commits (`feat:`, `fix:`, `docs:`, `chore:`) pero redactó todas las descripciones en español.

### Control de Errores de la IA

**Error detectado:** En el primer intento de commit, la IA utilizó mensajes completamente en inglés (`"chore: initial repository setup with .gitignore for Java project"`), ignorando la preferencia del alumno por el español.

**Corrección aplicada:** El alumno rechazó el commit mediante la herramienta de permisos de Claude Code e indicó explícitamente que quería los mensajes en español. La IA rectificó inmediatamente y todos los commits posteriores siguieron el formato correcto: prefijo en inglés + descripción en español (ej. `feat: anadir clase abstracta EntidadVideojuego con coordenadas, vida y sprite`).

Este caso ilustra un patrón frecuente: la IA tiende a usar inglés por defecto al seguir convenciones técnicas internacionales, y requiere supervisión activa para adaptarse al idioma del proyecto.

### Reflexión Crítica

**Ventajas:**
- **Velocidad de scaffolding:** La IA generó la estructura completa de clases, el flujo Git y la documentación UML en una sola sesión, una tarea que manualmente llevaría varias horas.
- **Coherencia entre capas:** Al tener visión global del proyecto, mantuvo consistencia entre el código Java, los diagramas UML y los casos de uso sin discrepancias.
- **Conocimiento de estándares:** Aplicó Conventional Commits, Git-Flow y AABB correctamente sin necesidad de consultas adicionales.

**Peligros:**
- **Pérdida de comprensión:** El alumno puede entregar código que no entiende si no supervisa activamente cada decisión. La velocidad de la IA puede convertirse en una trampa de aprendizaje.
- **Sobre-ingeniería silenciosa:** Sin restricciones explícitas, la IA tiende a añadir abstracciones innecesarias. En este proyecto intentó usar mensajes en inglés (convención técnica) ignorando el contexto académico en español.
- **Dependencia bajo presión:** En un examen con tiempo limitado, la tentación de delegar todo en la IA sin revisar puede provocar entregas con errores conceptuales que el alumno no sabe defender oralmente.

La clave es usar la IA como **par programador supervisado**, no como sustituto del criterio propio.
