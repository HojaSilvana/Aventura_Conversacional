package AventuraConversacional;

import java.io.Serializable;

public class Lisa extends NPC implements Serializable {

    private static final long serialVersionUID = 1L;

    public Lisa() {
        super("Lisa Garland", "Una enfermera fantasmagórica que parece querer ayudarte.");
    }

    @Override
    public void hablar(Jugador jugador) {
        System.out.println("Lisa Garland: 'Tal vez esto te ayude en tu camino. No sé qué te espera, pero necesitas estar preparado.'");
        if (!jugador.getInventario().tieneObjeto("llave zafiro")) {
            jugador.getInventario().agregarObjeto("llave zafiro", 1);
        } else {
            System.out.println("Lisa Garland: 'Ya tienes lo que necesitas de mí. Cuídate.'");
        }
    }
}
