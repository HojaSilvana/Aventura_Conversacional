package AventuraConversacional;

import java.util.*;
import java.io.Serializable;

public class Escenario implements Serializable {

    private static final long serialVersionUID = 1L;

    private Map<String, String> objetosUnicos = new HashMap<>();
    private String nombre;
    private String descripcion;
    private Map<String, Escenario> caminos;
    private List<NPC> npcs;
    private String minijuegoDisponible;
    private boolean tienePuertaCerrada;

    public Escenario(String nombre, String descripcion, String minijuegoDisponible) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.minijuegoDisponible = minijuegoDisponible;
        this.caminos = new HashMap<>();
        this.npcs = new ArrayList<>();
        this.tienePuertaCerrada = false;
    }

    public String getNombre (){

        return this.nombre;
    }

    public void agregarCamino(String direccion, Escenario escenario) {
        caminos.put(direccion, escenario);
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Map<String, Escenario> getCaminos() {
        return caminos;
    }

    public String getMinijuegoDisponible() {
        return minijuegoDisponible;
    }

    public List<NPC> getNPCs() {
        return npcs;
    }

    public void agregarNPC(NPC npc) {
        npcs.add(npc);
    }

    public void hablarConNPC(Jugador jugador) {
        if (npcs.isEmpty()) {
            System.out.println("No hay nadie con quien hablar en esta zona.");
        } else {
            for (NPC npc : npcs) {
                npc.hablar(jugador);
            }
        }
    }

    public boolean tienePuertaCerrada() {
        return tienePuertaCerrada;
    }

    public void setPuertaCerrada(boolean tienePuerta) {
        this.tienePuertaCerrada = tienePuerta;
    }



    public void agregarObjetoUnico(String nombre, String descripcion) {
        objetosUnicos.put(nombre, descripcion);
    }


    public void mostrarObjetosUnicos() {
        if (objetosUnicos.isEmpty()) {
            System.out.println("No hay objetos únicos en este escenario.");
        } else {
            System.out.println("Objetos únicos que cuentan algo de historia de la zona:");
            for (Map.Entry<String, String> entrada : objetosUnicos.entrySet()) {
                System.out.println("- " + entrada.getKey() + ": " + entrada.getValue());
            }
        }
    }

}
