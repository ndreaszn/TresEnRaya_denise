# Tres en Raya (Tic Tac Toe)

## Características

- **Tablero personalizable**: elige el tamaño del tablero de 3x3 hasta 10x10
- **Sistema de rondas**: configura cuántas rondas hay que ganar para ser el campeón
- **Puntuación**: lleva un registro de victorias y empates
- **Turnos aleatorios**: el juego elige aleatoriamente quién empieza cada ronda

## Cómo jugar

1. **Menú principal**
   - `1. Jugar` - iniciar una partida
   - `2. Configuración` - cambiar tamaño del tablero y rondas necesarias
   - `3. Salir` - cerrar el juego

2. **El juego**
   - Wl tablero muestra números del 1 al 9 (o más dependiendo del tamaño)
   - Escribe el número de la posición donde quieres colocar tu símbolo
   - El primer jugador en hacer una línea (horizontal, vertical o diagonal) gana la ronda
   - Juega hasta que alguien gane el número de rondas configuradas

## Configuración

### Tamaño del tablero
- Mínimo: 3x3
- Máximo: 10x10
- Por defecto: 3x3

### Rondas para ganar
- Mínimo: 1
- Máximo: 10
- Por defecto: 3

## Puntuación

Después de cada ronda se muestra:
- Victorias del jugador 1
- Victorias del jugador 2
- Empates

Al final del juego se declara un ganador y se muestra la puntuación final.
