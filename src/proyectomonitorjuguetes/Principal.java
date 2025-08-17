package proyectomonitorjuguetes;

/**
 *
 * @author Tomas Charubi
 */
public class Principal {

    public static void main(String[] args) {
        Monitor monitor = new Monitor();
        //Cada Hilo es un juguete y solo se hace una cosa a la vez
        //Basado en seccion critica (Un juguete a la vez)
        Thread hilo1 = new Thread(new Etapa_p1(monitor));
        Thread hilo2 = new Thread(new Etapa_p2(monitor));
        Thread hilo3 = new Thread(new Etapa_p3(monitor));
        hilo1.start();
        hilo2.start();
        hilo3.start();
    }
}
