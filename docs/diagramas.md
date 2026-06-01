# Diagramas UML — Space Defender

Archivo auxiliar con los diagramas PlantUML en texto plano para renderizado externo.
Todos estos diagramas están también incrustados en el README.md principal.

---

## Diagrama de Clases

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
  + {abstract} actualizar() : void
  + estaVivo() : boolean
  + recibirDanio(cantidad : int) : void
}

class Jugador {
  - puntos : int
  + mover(direccion : String) : void
  + sumarPuntos(cantidad : int) : void
}

class Enemigo {
  + actualizar() : void
  + getPuntosRecompensa() : int
}

class MotorJuego {
  - estado : EstadoJuego
  - entidades : List<EntidadVideojuego>
  + iniciarPartida(jugador : Jugador) : void
  + pausar() : void
  + reanudar() : void
  + actualizar() : void
  + detectarColision(a, b : EntidadVideojuego) : boolean
  + procesarColisiones() : void
}

enum EstadoJuego {
  MENU
  JUGANDO
  PAUSA
  GAME_OVER
}

class SistemaPuntuacion {
  - puntuacion : int
  - vidas : int
  - nivel : int
  + guardarEstado(nombre, x, y) : String
  + cargarEstado(datos : String) : void
}

class Main {
  + {static} main(args : String[]) : void
}

EntidadVideojuego <|-- Jugador
EntidadVideojuego <|-- Enemigo
MotorJuego "1" *-- "0..*" EntidadVideojuego
MotorJuego "1" *-- "1" SistemaPuntuacion
MotorJuego +-- EstadoJuego
Main ..> MotorJuego : usa

@enduml
```

---

## Diagrama de Casos de Uso

```plantuml
@startuml
skinparam style strictuml
left to right direction

actor Jugador as J

rectangle "Space Defender" {
  usecase "CU-01 Iniciar Partida" as CU01
  usecase "CU-02 Mover Nave" as CU02
  usecase "CU-03 Pausar / Reanudar" as CU03
  usecase "CU-04 Detectar Colision" as CU04
  usecase "CU-05 Quick Save" as CU05
  usecase "CU-06 Quick Load" as CU06
  usecase "CU-07 Ver Estadisticas" as CU07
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
