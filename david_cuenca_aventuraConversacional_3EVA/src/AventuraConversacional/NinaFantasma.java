package AventuraConversacional;

import java.io.Serializable;
public class NinaFantasma extends NPC implements Serializable{

    private static final long serialVersionUID = 1L;

    public NinaFantasma() {
        super("Niña Fantasma", "Una niña misteriosa que juega contigo y ofrece pistas.");
    }

    @Override
    public void hablar(Jugador jugador) {
        System.out.println("Niña Fantasma: 'Oh, has llegado hasta aquí! Felicidades por haber superado el tutorial!'");
        System.out.println("El juego ha terminado. Gracias por jugar.");
        System.exit(0);
    }
}

