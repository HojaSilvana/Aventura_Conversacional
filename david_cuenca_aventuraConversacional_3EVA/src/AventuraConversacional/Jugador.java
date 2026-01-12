package AventuraConversacional;

import java.util.*;
import java.io.Serializable;

public class Jugador implements Serializable{

    private static final long serialVersionUID = 1l;

    private String nombre;
    private int vida;
    private Inventario inventario;
    private Escenario ubicacion;
    private int enemigosDerrotados;

    public Jugador(String nombre, int vida) {
        this.nombre = nombre;
        this.vida = vida;
        this.inventario = new Inventario();
        this.enemigosDerrotados = 0;
    }

    public Inventario getInventario(){
        return inventario;
    }

    public Escenario getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Escenario ubicacion) {
        this.ubicacion = ubicacion;
    }

    public int getVida() {
        return vida;
    }

    public void recibirDanio(int danio) {
        vida -= danio;
    }

    public int getEnemigosDerrotados() {
        return enemigosDerrotados;
    }

    public void incrementarEnemigosDerrotados() {
        enemigosDerrotados++;
    }

    public void incrementarVida(int cantidad) {
        vida = Math.min(vida + cantidad, 100);
        System.out.println("Tu salud ahora es: " + vida);
    }


    public void moverse(String destino, Map<String, Escenario> escenarios) {
        if (ubicacion.getCaminos().containsKey(destino)) {
            setUbicacion(ubicacion.getCaminos().get(destino));
            System.out.println("Te has movido a " + ubicacion.getNombre());
        } else {
            System.out.println("No puedes ir allí desde aquí.");
        }
    }

    public void explorar() {
        System.out.println("Explorando la zona...");
        
        if (ubicacion.getMinijuegoDisponible() != null) {
            System.out.println("Parece que aquí se puede jugar a " + ubicacion.getMinijuegoDisponible() + ".");
        }
        
        if (!ubicacion.getNPCs().isEmpty()) {
            System.out.println("Encuentras a alguien en la zona: ");
            for (NPC npc : ubicacion.getNPCs()) {
                System.out.println(" - " + npc.getNombre() + ": " + npc.getDescripcion());
            }
        } else {
            System.out.println("No hay nadie en esta zona.");
        }
    }
      public boolean encontrarMonstruo() {
        Random rand = new Random();
        int probabilidad = rand.nextInt(100); // Genera un número entre 0 y 99
        return probabilidad < 50; // 50% de probabilidad de encontrar un monstruo
    }
}