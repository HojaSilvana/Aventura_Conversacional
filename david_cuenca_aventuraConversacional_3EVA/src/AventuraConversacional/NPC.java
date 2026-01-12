package AventuraConversacional;

import java.io.Serializable;

public abstract class NPC implements Interactuar, Serializable{

    private static final long serialVersionUID = 1L;

    protected String nombre;
    protected String descripcion;

    public NPC(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
    
    @Override
    public void interactuar (Jugador jugador){
        hablar(jugador);
    }

    // Método abstracto que cada NPC implementará de manera diferente
    public abstract void hablar(Jugador jugador);

}

