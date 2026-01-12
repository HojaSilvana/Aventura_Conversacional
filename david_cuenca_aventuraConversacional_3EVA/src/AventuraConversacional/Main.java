package AventuraConversacional;

import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Jugador jugador;

        System.out.println("Bienvenido a Silent Hill");
        System.out.println("1. Nueva partida");
        System.out.println("2. Cargar partida");
        System.out.print("Selecciona una opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        if (opcion == 2) {
            jugador = cargarPartida();
            if (jugador == null) {
                System.out.println("No se pudo cargar la partida. Se iniciará una nueva.");
                jugador = new Jugador("Protagonista", 100);
            }
        } else {
            jugador = new Jugador("Protagonista", 100);
        }

        Juego juego = new Juego();
        juego.setJugador(jugador);
        juego.iniciar();
    }

    private static Jugador cargarPartida() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("partida.dat"))) {
            return (Jugador) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(" No se ha podido cargar la partida.");
            return null;
        }
    }
}
