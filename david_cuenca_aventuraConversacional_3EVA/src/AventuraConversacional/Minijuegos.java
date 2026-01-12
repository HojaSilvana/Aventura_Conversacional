package AventuraConversacional;
import java.util.*;

public class Minijuegos {
    private static final Scanner entrada = new Scanner(System.in);
    private static char[][] tablero;
    private static int contadorJugadasJugador1;
    private static int contadorJugadasJugador2;

    public static boolean piedraPapelTijera() throws OpcionInvalidaExcepcion {
        String[] opciones = {"piedra", "papel", "tijera"};
        String eleccionComputadora = opciones[new Random().nextInt(opciones.length)];
        String eleccionUsuario = "";

        try {
            System.out.print("Elige piedra, papel o tijera: ");
            eleccionUsuario = entrada.nextLine().toLowerCase();

            // Validación de la entrada del usuario
            if (!eleccionUsuario.equals("piedra") &&
                    !eleccionUsuario.equals("papel") &&
                    !eleccionUsuario.equals("tijera")) {
                // Solo lanza la excepción aquí
                throw new OpcionInvalidaExcepcion("Debes elegir piedra, papel o tijera");
            }

        } catch (OpcionInvalidaExcepcion oie) {
            //Lanzo el mensaje para tratarlo en el switch
            throw oie;
        }

        // Lógica del juego sin usar 'else'
        if (eleccionUsuario.equals(eleccionComputadora)) {
            System.out.println("Empate! Ambos eligieron " + eleccionComputadora);
            return false;
        }

        if (eleccionUsuario.equals("piedra") && eleccionComputadora.equals("tijera") ||
                eleccionUsuario.equals("papel") && eleccionComputadora.equals("piedra") ||
                eleccionUsuario.equals("tijera") && eleccionComputadora.equals("papel")) {
            System.out.println("¡Ganaste! Computadora eligió " + eleccionComputadora);
            return true;
        }

        // Si no es ninguna de las condiciones anteriores, el usuario pierde
        System.out.println("Perdiste. Computadora eligió " + eleccionComputadora);
        return false;
    }


    public static boolean tresEnRaya() {
        tablero = new char[5][5];
        contadorJugadasJugador1 = 0;
        contadorJugadasJugador2 = 0;
        iniciarTablero();
        boolean turnoJugador = true;

        while (contadorJugadasJugador1 + contadorJugadasJugador2 < 9) {
            tablero3enRaya();
            if (turnoJugador) {
                colocarFicha();
                if (verificarGanador('X')) {
                    System.out.println("¡Has ganado el Tres en Raya!");
                    return true;
                }
            } else {
                colocarFicha2();
                if (verificarGanador('O')) {
                    System.out.println("Perdiste el Tres en Raya.");
                    return false;
                }
            }
            turnoJugador = !turnoJugador;
        }
        System.out.println("Empate en el Tres en Raya.");
        return false;
    }

    public static void colocarFicha() {
        int decisionJugador;
        do {
            System.out.println("En qué casilla quieres poner la ficha? Elige un número del 1 al 9 que no tenga una ficha");

            try {
                decisionJugador = entrada.nextInt(); // Aquí se podría lanzar InputMismatchException si no es un número
                entrada.nextLine(); // Limpia el buffer de la entrada
                if (decisionJugador < 1 || decisionJugador > 9) {
                    System.out.println("El número debe estar entre 1 y 9. Intenta nuevamente.");
                    continue;
                }
                boolean fichaColocada = false;
                switch (decisionJugador) {
                    case 1: fichaColocada = colocarFicha(0, 0); break;
                    case 2: fichaColocada = colocarFicha(0, 2); break;
                    case 3: fichaColocada = colocarFicha(0, 4); break;
                    case 4: fichaColocada = colocarFicha(2, 0); break;
                    case 5: fichaColocada = colocarFicha(2, 2); break;
                    case 6: fichaColocada = colocarFicha(2, 4); break;
                    case 7: fichaColocada = colocarFicha(4, 0); break;
                    case 8: fichaColocada = colocarFicha(4, 2); break;
                    case 9: fichaColocada = colocarFicha(4, 4); break;
                    default: System.out.println("Dirección no válida");
                }
                if (fichaColocada) break;
                else System.out.println("Esa casilla ya está ocupada. Prueba otra");
            } catch (InputMismatchException ime) {
                System.out.println("No puedes utilizar esa entrada para elegir una casilla del tablero. Elige otra");
                entrada.nextLine(); // Limpia el buffer de la entrada para evitar bucles infinitos
            }
        } while (true);
    }


    public static void colocarFicha2() {
        Random numeroRandom = new Random();
        int filaAleatoria, columnaAleatoria;
        do {
            filaAleatoria = numeroRandom.nextInt(5);
            columnaAleatoria = numeroRandom.nextInt(5);
        } while (tablero[filaAleatoria][columnaAleatoria] != ' ');
            tablero[filaAleatoria][columnaAleatoria] = 'O';
            contadorJugadasJugador2++;
    }

    public static boolean colocarFicha(int fila, int columna) {
        if (tablero[fila][columna] == ' ') {
            tablero[fila][columna] = 'X';
            contadorJugadasJugador1++;
            return true;
        }
        return false;
    }

    public static void iniciarTablero() {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                if (i == 1 || i == 3) tablero[i][j] = '-';
                else if (j == 1 || j == 3) tablero[i][j] = '|';
                else tablero[i][j] = ' ';
            }
        }
    }

    public static void tablero3enRaya() {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print(tablero[i][j] + "  ");
            }
            System.out.println();
        }
    }

    public static boolean verificarGanador(char simbolo) {
        for (int i = 0; i < 5; i += 2)
            if (tablero[i][0] == simbolo && tablero[i][2] == simbolo && tablero[i][4] == simbolo) return true;
        for (int j = 0; j < 5; j += 2)
            if (tablero[0][j] == simbolo && tablero[2][j] == simbolo && tablero[4][j] == simbolo) return true;
        return (tablero[0][0] == simbolo && tablero[2][2] == simbolo && tablero[4][4] == simbolo) ||
               (tablero[0][4] == simbolo && tablero[2][2] == simbolo && tablero[4][0] == simbolo);
    }

    public static boolean adivinanza() throws EntradaSinLetrasException {
        String[] preguntas = {
                "En Silent Hill todo lo cubro, sin mí, el miedo sería menor. ¿Qué soy?",
                "Soy un lugar de culto en el pueblo, donde los seguidores buscan respuestas. ¿Qué soy?",
                "Me escondo en la niebla, acechando en la oscuridad. ¿Quién soy?"
        };
        String[] respuestas = {"niebla", "iglesia", "monstruo"};
        int indice = new Random().nextInt(preguntas.length);

        System.out.print(preguntas[indice] + " ");
        String respuestaUsuario = entrada.nextLine().toLowerCase();

        try {
            /* Aqui voy a intentar validad manualmente toda la longitud de la palabra, y si hay un numero entonces
            capturamos la excepcion. Se podría hacer manualmente con contains pero he buscado si habia un metodo (isLetter)
            para poder simplificar el codigo */
            for (int i = 0; i < respuestaUsuario.length(); i++) {
                if (!Character.isLetter(respuestaUsuario.charAt(i))) {
                    throw new EntradaSinLetrasException("No has introducido una palabra, los números no valen.");
                }
            }
        } catch (EntradaSinLetrasException esle) {
            throw new EntradaSinLetrasException("No puedes introducir numeros en tu respuesta");
        }

        if (respuestaUsuario.equals(respuestas[indice])) {
            System.out.println("¡Correcto! Has acertado la adivinanza.");
            return true;
        } else {
            System.out.println("Incorrecto. La respuesta era: " + respuestas[indice]);
            return false;
        }
    }
}


