package AventuraConversacional;

import java.io.Serializable;
public class Monstruo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombre;
    private int vida;
    
    public Monstruo(String nombre, int vida) {
        this.nombre = nombre;
        this.vida = vida;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getVida() {
        return vida;
    }
    
    public void recibirDanio(int danio) {
        vida -= danio;
    }

}



