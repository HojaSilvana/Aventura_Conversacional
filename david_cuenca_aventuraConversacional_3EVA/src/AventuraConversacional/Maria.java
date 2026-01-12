package AventuraConversacional;

import java.io.Serializable;


public class Maria extends NPC implements Serializable {

    private static final long serialVersionUID = 1L;
    public Maria() {
        super("Maria", "Una chica que te recuerda mucho a tu esposa desaparecida.");
    }

    @Override
    public void hablar(Jugador jugador) { 
        if (jugador.getEnemigosDerrotados() >= 3 && !jugador.getInventario().tieneObjeto("llave ruby")) {
            System.out.println("Maria: 'Bien, creo que tienes el temple suficiente para avanzar al corazón de Silent Hill.'");
            jugador.getInventario().agregarObjeto("llave ruby", 1);
        } else if (!jugador.getInventario().tieneObjeto("llave ruby")) {
            System.out.println("Maria: 'Parece que la oscuridad te sigue. Pero si realmente quieres continuar... demuestra que puedes luchar. Derrota a 3 enemigos y vuelve a hablar conmigo.'");
        } else {
            System.out.println("Maria: 'Deberías ir a la iglesia, puede que sea un buen lugar donde empezar a buscar respuestas'");
        }
    }
}
