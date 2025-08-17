package proyectomonitorjuguetes;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author tomas
 */
public class Etapa_p1 implements Runnable {

    Monitor etapa;

    public Etapa_p1(Monitor e) {
        etapa = e;
    }

    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            try {
                etapa.ensamblarJuguete();
            } catch (InterruptedException ex) {
                Logger.getLogger(Etapa_p1.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

}
