Hola Jose! 

Le he estado dando una vuelta a la práctica anterior para introducir colecciones pero es que ya las había implementado en su momento
porque estuve investigando antes de darlo en clase como guardar objetos de una forma mas limpia:

Las colecciones que hay en la práctica son las siguientes:

Clase escenarios:
- Mapa para guardar una relacion de los escenarios que se conectan por caminos que se
de forma única formando un mapa 
- Una lista para los NPC ya que se pueden repetir en zonas a lo largo del juego

Clase Inventario:
- Un mapa para guardar los objetos con una descripción y una cantidad.
- Una lista para los monstruos que también pueden aparecer repetidos en diferentes sitios
- Un Set para los miniJuegosCompletados ya que una vez que completamos uno y lo añadimos,
no queremos volver a tener un miniJuego con ese mismo nombre

Clase Juego:
- Una mapa para guardar escenarios con su descripción y el tipo que es
- La lista de los monstruos
- Los minijuegos para guardarse de forma exclusiva con un Set 

Clase Minijuegos:
- Hay un array bidimensional para el tablero de las tres en raya. No es una coleccion
como tal pero sirve para guardar datos también.


Cosas nuevas añadidas:
- En la clase Escenario, un HashMap donde guardaremos objetos unicos con una descripción 
para que nos cuenten algo de descripción adicional del entorno y por si en un futuro se 
añadiese un minijuego de preguntas de sitios donde has estado (tal como ocurre en alguna
entrega de Silent Hill) podria simular un poco esa mecánica o incluso desarrollar el metodo
para volver a zonas desde mas adelante a recoger un objeto que habias visto anteriormente, ya
que en Silent Hill todas las zonas acaban estando interconectadas.

- He cambiado el List de los Minijuegos por el Set mencionado anteriormente porque me
parecia mas apropiado que no se repitieran los nombres ahora que ya conozco que se pueden
crear listas sin nombres repetidos.
