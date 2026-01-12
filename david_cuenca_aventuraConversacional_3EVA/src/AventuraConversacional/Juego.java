package AventuraConversacional;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.*;

public class Juego {

    private Jugador jugador;
    private Map<String, Escenario> escenarios;
    private List<Monstruo> monstruos;
    private Set<String> miniJuegosCompletados;
    public static Scanner entrada = new Scanner(System.in); //creo un Scanner global porque sino me da error cada vez que reinicio un metodo y creo un nuevo scanner
    private int enemigosDerrotados;
    

    public Juego() {
        jugador = new Jugador("Protagonista", 100);
        escenarios = new HashMap<>();
        monstruos = new ArrayList<>();
        miniJuegosCompletados = new HashSet<>();
        enemigosDerrotados = 0;

        inicializarEscenarios();
        inicializarNPCs();
        inicializarMonstruos();
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    private void inicializarEscenarios() {

        Escenario calles = new Escenario("Calles de Silent Hill", "Una espesa niebla cubre todo el entorno. Se escuchan pasos en la distancia.", null);
        calles.agregarObjetoUnico("Llave oxidada", "Una vieja llave cubierta de óxido esta tirada en el suelo, parece que hace mucho tiempo que nadie pasa por aquí");

        Escenario hospital = new Escenario("Hospital Abandonado", "Las paredes están cubiertas de moho y hay documentos esparcidos por el suelo.", "piedraPapelTijera");
        hospital.agregarObjetoUnico("Ambulancia", "Es posible que hubiese algún tipo de incidente fuera de lo común? Lleva apagada mucho tiempo.");

        Escenario escuela = new Escenario("Escuela Maldita", "Los murales tienen mensajes escritos con sangre. Se escuchan susurros extraños.", "tresEnRaya");
        escuela.agregarObjetoUnico("Piedra misteriosa", "Una piedra que emite un tenue brillo rojo. Está caliente al tacto.");

        Escenario apartamentos = new Escenario("Apartamentos Oscuros", "Pasillos estrechos y puertas cerradas con acertijos por resolver.", "adivinanza");
        apartamentos.agregarObjetoUnico("Carta en el suelo", "Una carta dirigida a María Perez en 1982, ¿seguirá por aquí?");

        Escenario iglesia = new Escenario("Iglesia del Culto", "Un santuario oscuro donde el destino del jugador será revelado.",null);
        iglesia.agregarObjetoUnico("Crucifico roto", "¿Parece que alguien intento defenderse con la imagen de Dios?");
        
        // Conectar escenarios
        calles.agregarCamino("hospital", hospital);
        calles.agregarCamino("escuela", escuela);
        hospital.agregarCamino("calles", calles); // Permite volver a las calles
        hospital.agregarCamino("apartamentos", apartamentos);
        escuela.agregarCamino("calles", calles); // Permite volver a las calles
        escuela.agregarCamino("hospital", hospital); // Permite ir al hospital desde la escuela
        apartamentos.agregarCamino("hospital", hospital); // Permite volver al hospital
        apartamentos.agregarCamino("iglesia", iglesia);
        iglesia.agregarCamino("apartamentos", apartamentos);      
        calles.agregarCamino("hospital", hospital);
        calles.agregarCamino("escuela", escuela);
        hospital.agregarCamino("apartamentos", apartamentos);
        escuela.agregarCamino("iglesia", iglesia);
        apartamentos.agregarCamino("iglesia", iglesia);

       
        
        escenarios.put("calles", calles);
        escenarios.put("hospital", hospital);
        escenarios.put("escuela", escuela);
        escenarios.put("apartamentos", apartamentos);
        escenarios.put("iglesia", iglesia);

    }

    private void inicializarNPCs() {

        NPC lisa = new Lisa();
        NPC maria = new Maria();
        NPC niñaFantasma = new NinaFantasma();
        
        escenarios.get("apartamentos").agregarNPC(maria);
        escenarios.get("hospital").agregarNPC(lisa);
        escenarios.get("iglesia").agregarNPC(niñaFantasma);

    }

    private void inicializarMonstruos() {
        monstruos.add(new Monstruo("Enfermera Monstruosa", 30));
        monstruos.add(new Monstruo("Criatura de la Sombra", 40));
    }


    public void iniciar() {


        if (jugador.getUbicacion() == null) {
            System.out.println("  ______   ______  __        ________  __    __  ________        __    __  ______  __        __       ");
            System.out.println(" /      \\ |      \\|  \\      |        \\|  \\  |  \\|        \\      |  \\  |  \\|      \\|  \\      |  \\      ");
            System.out.println("|  $$$$$$\\ \\$$$$$$| $$      | $$$$$$$$| $$\\ | $$ \\$$$$$$$$      | $$  | $$ \\$$$$$$| $$      | $$      ");
            System.out.println("| $$___\\$$  | $$  | $$      | $$__    | $$$\\| $$   | $$         | $$__| $$  | $$  | $$      | $$      ");
            System.out.println(" \\$$    \\   | $$  | $$      | $$  \\   | $$$$\\ $$   | $$         | $$    $$  | $$  | $$      | $$      ");
            System.out.println(" _\\$$$$$$\\  | $$  | $$      | $$$$$   | $$\\$$ $$   | $$         | $$$$$$$$  | $$  | $$      | $$      ");
            System.out.println("|  \\__| $$ _| $$_ | $$_____ | $$_____ | $$ \\$$$$   | $$         | $$  | $$ _| $$_ | $$_____ | $$_____ ");
            System.out.println(" \\$$    $$|   $$ \\| $$     \\| $$     \\| $$  \\$$$   | $$         | $$  | $$|   $$ \\| $$     \\| $$     \\");
            System.out.println("  \\$$$$$$  \\$$$$$$ \\$$$$$$$$ \\$$$$$$$$ \\$$   \\$$    \\$$          \\$$   \\$$ \\$$$$$$ \\$$$$$$$$ \\$$$$$$$$");
            System.out.println("                                                                                                      ");
            System.out.println("                                                                                                      ");
            System.out.println("                                                                                                      ");

            jugador.setUbicacion(escenarios.get("calles"));
            System.out.println("Te encuentras en las calles de Silent Hill");
            System.out.println("Bienvenido a Silent Hill");
            System.out.println();
            System.out.println("Has llegado a este oscuro y desolado pueblo en busca de tu hija desaparecida. Mientras la niebla lo envuelve todo, los ecos del pasado parecen \r\n"
                    + "llamar tu atención. A medida que exploras, los misterios de este lugar olvidado empiezan a desvelarse, y pronto te darás cuenta de que encontrar a tu hija \r\n"
                    + "será solo el principio de algo mucho más aterrador. ¿Estás preparado para enfrentarte a lo que se oculta en las sombras de Silent Hill?");

            System.out.println();
            jugador.getInventario().agregarObjeto("balas", 10);
        } else {
            System.out.println("Has cargado una partida en: " + jugador.getUbicacion().getNombre());

        }

        while (jugador.getVida() > 0) {
            System.out.println(jugador.getUbicacion().getDescripcion());
            System.out.println();
            System.out.println("Vida: " + jugador.getVida());
            System.out.println("¿Qué quieres hacer?");
            System.out.println("- 1 Mover");
            System.out.println("- 2 Explorar");
            System.out.println("- 3 Hablar");
            System.out.println("- 4 Jugar");
            System.out.println("- 5 Combatir");
            System.out.println("- 6 Inventario");
            System.out.println("- 7 Ver entorno");
            System.out.println("- 7 Salir del Juego (escribe salir)");
            
            String accion = entrada.nextLine().toLowerCase();
            
            if (accion.equalsIgnoreCase("salir")) {
                System.out.println("Abandonando Silent Hill... ");
                break;
            } else if (accion.equalsIgnoreCase("explorar")) {
                jugador.explorar();
            } else if (accion.equalsIgnoreCase("mover")) {
                System.out.print("¿A dónde quieres ir? (calles/hospital/escuela/apartamentos/iglesia): ");
                String destino = entrada.nextLine().toLowerCase();
                if (destino.equals("iglesia")) {
                    if (jugador.getInventario().tieneObjeto("llave zafiro") && jugador.getInventario().tieneObjeto("llave ruby")) {
                    System.out.println("Has usado la Llave Zafiro y la Llave Ruby para abrir la puerta de la Iglesia.");
                    jugador.moverse(destino, escenarios);
                    } else {
                    System.out.println("La puerta de la Iglesia está cerrada. Necesitas la Llave Zafiro y la Llave Ruby para entrar.");
                    }   
                } else {
                    jugador.moverse(destino, escenarios);
                }
            } else if (accion.equalsIgnoreCase("hablar")) {
               jugador.getUbicacion().hablarConNPC(jugador);
               verificarEntregaLlaves();
            } else if (accion.equalsIgnoreCase("jugar")) {
                iniciarMinijuego();
            } else if (accion.equalsIgnoreCase("combatir")) {
                iniciarCombate();
            } else if (accion.equalsIgnoreCase("inventario")) {
                jugador.getInventario().mirarInventario();
            } else if (accion.equalsIgnoreCase("ver entorno")) {
                jugador.getUbicacion().mostrarObjetosUnicos();
            } else if (accion.equals("usar objeto")) {
                System.out.print("¿Qué objeto quieres usar?: ");
                String objeto = entrada.nextLine();
                jugador.getInventario().utilizarObjeto(objeto, jugador);
            }else {
                System.out.println("Acción no reconocida. Intenta de nuevo.");
            }
        }
        
        if (jugador.getVida() <= 0) {
            System.out.println("Game Over. Has sido vencido en Silent Hill...");
        }

        System.out.print("¿Deseas guardar la partida? (s/n): ");
        String respuesta = entrada.nextLine();
        if (respuesta.equalsIgnoreCase("s")) {
            guardarPartida(jugador);
        }

    }
    
    public void verificarEntregaLlaves() {
        if (jugador.getUbicacion().getNombre().equals("hospital") && !jugador.getInventario().tieneObjeto("llave zafiro")) {
            System.out.println("Lisa Garland te entrega la llave Zafiro.");
            jugador.getInventario().agregarObjeto("llave zafiro", 1);
        }
        if (jugador.getUbicacion().getNombre().equals("apartamentos") && !jugador.getInventario().tieneObjeto("llave ruby") && enemigosDerrotados >= 3) {
            System.out.println("Maria te entrega la llave Ruby por haber derrotado a 3 enemigos.");
            jugador.getInventario().agregarObjeto("llave ruby", 1);
        }
    }
        

    private void iniciarMinijuego() {

        String minijuego = jugador.getUbicacion().getMinijuegoDisponible();
        if (minijuego == null) {
            System.out.println("No puedes jugar minijuegos en este lugar.");
        } else if (miniJuegosCompletados.contains(minijuego)) {
            System.out.println("Ya has completado este minijuego y no puedes volver a jugarlo.");
        } else {
            boolean ganado = false;
            try {
                switch (minijuego) {
                    case "piedraPapelTijera":
                        ganado = Minijuegos.piedraPapelTijera();
                        break;
                    case "tresEnRaya":
                        ganado = Minijuegos.tresEnRaya();
                        break;
                    case "adivinanza":
                        ganado = Minijuegos.adivinanza();
                        break;
                    default:
                        System.out.println("No hay minijuegos disponibles aquí.");
                        return;
                }
            } catch (OpcionInvalidaExcepcion oie) {
                System.out.println("No has elegido una opción valida: " + oie.getMessage());
            }catch(EntradaSinLetrasException esle){
                System.out.println("No has introducido una palabra de forma correcta: " + esle.getMessage());
            } catch (Exception e){
                System.out.println("Error inesperado: " + e.getMessage());
            }


            miniJuegosCompletados.add(minijuego);
            if (ganado) {
                otorgarRecompensa();
            } else {
                jugador.recibirDanio(10);
                System.out.println("Has fallado el minijuego y recibes daño.");
            }
        }
    }

    private void otorgarRecompensa() {
        System.out.println("¡Has recibido una recompensa por completar el minijuego!. Mira tu inventario.");
        jugador.getInventario().agregarObjeto("pocion", 1);
    }

    public void verificarEncuentroMonstruo() {
        if (!monstruos.isEmpty() && new Random().nextInt(100) < 50) { // 50% de probabilidad de aparición
            System.out.println("¡Un monstruo aparece en la zona!");
            iniciarCombate();
        }
    }

public void iniciarCombate() {
    if (!jugador.encontrarMonstruo()) {
        System.out.println("No encontraste ningún monstruo en esta ocasión.");
        return;
    }

    // Generar un nuevo monstruo aleatorio en cada combate
    Monstruo monstruo = generarMonstruoAleatorio();
    System.out.println("¡Un monstruo aparece! Es " + monstruo.getNombre() + "!");

    
    while (jugador.getVida() > 0 && monstruo.getVida() > 0) {
        System.out.println("Tu vida: " + jugador.getVida() + " | Vida del monstruo: " + monstruo.getVida());
        System.out.print("¿Atacar, disparar, curar o huir?: ");
        String accion = entrada.nextLine().toLowerCase();

        if (accion.equals("atacar")) {
            monstruo.recibirDanio(10);
            System.out.println("Golpeas al monstruo y él te ataca de vuelta.");

            if (monstruo.getVida() > 0) {
                jugador.recibirDanio(10);
                System.out.println(monstruo.getNombre() + " te ataca y te causa 5 de daño.");
            }

        } else if (accion.equals("disparar")) {

            try { /*aqui quito el else que tenia y hacia referencia a no tener balas porque si lo dejo puesto entonces nunca
                habría posibilidad de entrar en el catch */
                if (jugador.getInventario().tieneObjeto("balas")) {
                    jugador.getInventario().restarObjeto("balas", 1);
                    monstruo.recibirDanio(15);
                    System.out.println("Disparas al enemigo y le haces más daño.");

                    if (monstruo.getVida() > 0) {
                        jugador.recibirDanio(10);
                        System.out.println("Tras esto, el monstruo te golpea y te inflige daño");
                    }
                }
            } catch (ObjetoNoDisponibleException onde) {
                System.out.println("No puedes disparar: " + onde.getMessage());;
            }
        } else if (accion.equals("curar")) { //Aqui ocurre lo mismo que en disparar

            try {
                jugador.getInventario().utilizarObjeto("pocion", jugador);
                System.out.println("Has usado una poción y recuperado vida.");
            } catch (ObjetoNoDisponibleException onde) {
                System.out.println("No puedes curarte: " + onde.getMessage());
            }

        } else if (accion.equals("huir")) {
            System.out.println("Escapas del combate, pero recibiste un ultimo golpe antes de escapar.");
            jugador.recibirDanio(10);
            return;
        } else {
            System.out.println("Acción no válida.");
        }
    }
        if (monstruo.getVida() <= 0) {
            System.out.println("¡Has derrotado al " + monstruo.getNombre() + "!");
            monstruos.remove(monstruo);
            jugador.getInventario().agregarObjeto("balas", 1);
            jugador.incrementarEnemigosDerrotados();
        }
    }   

        public Monstruo generarMonstruoAleatorio() {
        Random rand = new Random();
        String[] nombres = {"Enfermera Monstruosa", "Criatura de la Sombra", "Pyramid head", "Demonio Retorcido"};
        int[] vidas = {30, 40, 50, 60};

        int indice = rand.nextInt(nombres.length);
        return new Monstruo(nombres[indice], vidas[indice]);
    }

    private void guardarPartida(Jugador jugador) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("partida.dat"))) {
            oos.writeObject(jugador);
            System.out.println("La partida se ha guardado correctamente.");
        } catch (IOException e) {
            System.out.println("No se ha guarrdado la partida.");
            e.printStackTrace();
        }
    }


}




