package AventuraConversacional;

import java.util.*;
import java.io.Serializable;

public class Inventario implements Serializable {

    private static final long serialVersionUID = 1L;
    private Map<String, Integer> objetos;

    public Inventario() {
        this.objetos = new HashMap<>();
    }

    public void mirarInventario() {
        System.out.println("Inventario: ");
        if (objetos.isEmpty()) {
            System.out.println("El inventario está vacío.");
        } else {
            List<String> nombresObjetos = new ArrayList<>(objetos.keySet()); // Obtiene una lista de claves
            for (int i = 0; i < nombresObjetos.size(); i++) {
                String objeto = nombresObjetos.get(i);
                int cantidad = objetos.get(objeto);
                System.out.println("- " + objeto + ": " + cantidad);
            }
        }
        System.out.println();
    }

    public void agregarObjeto(String objeto, int cantidad) {
        objetos.put(objeto, objetos.getOrDefault(objeto, 0) + cantidad);
        System.out.println("Has obtenido " + cantidad + " " + objeto + "(s).");
    }

    public boolean utilizarObjeto(String objeto, Jugador jugador) {
    if (!tieneObjeto(objeto)) {
        System.out.println("No tienes " + objeto + " en el inventario.");
        return false;
    }
        switch (objeto.toLowerCase()) {
            case "pocion":
                System.out.println("Has usado una poción y recuperado 10 puntos de vida.");
                jugador.incrementarVida(10);
                break;
            case "llave zafiro":
                System.out.println("Has usado la llave zafiro para abrir una puerta misteriosa.");
                break;
            case "llave ruby":
                System.out.println("Has usado la llave ruby para desbloquear un cofre.");
                break;
            case "balas":
                System.out.println("Has disparado una bala.");
                break;
            default:
                System.out.println("No puedes utilizar este objeto ahora mismo.");
                return false;
        }

    restarObjeto(objeto, 1);
    return true;
}
    public void restarObjeto(String objeto, int cantidad) throws ObjetoNoDisponibleException {
        if (objetos.containsKey(objeto)) {
            int cantidadActual = objetos.get(objeto);
            int nuevaCantidad = cantidadActual - cantidad;

            if (nuevaCantidad >= 0) {
                if (nuevaCantidad > 0) {
                    objetos.put(objeto, nuevaCantidad);
                } else {
                    objetos.remove(objeto); // ya no quedan
                }
                System.out.println("Se han restado " + cantidad + " " + objeto + ". Ahora tienes: " + objetos.getOrDefault(objeto, 0));
            } else {
                throw new ObjetoNoDisponibleException("No tienes suficientes " + objeto + ". Tienes " + cantidadActual + ", pero necesitas " + cantidad + ".");
            }
        } else {
            throw new ObjetoNoDisponibleException("No tienes " + objeto + " en el inventario.");
        }
    }



    public boolean tieneObjeto(String objeto) {
        Integer cantidad = objetos.get(objeto);
        return cantidad != null && cantidad > 0;
    }  

}
