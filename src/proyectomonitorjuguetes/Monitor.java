package proyectomonitorjuguetes;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author tomas
 */
public class Monitor {
    
    private Lock llave;
    private Condition A, B, C;
    private int b1, b2, b3;
    
    public Monitor() {
        llave = new ReentrantLock();
        A = llave.newCondition();
        B = llave.newCondition();
        C = llave.newCondition();
        b1 = 1;
        b2 = 0;
        b3 = 0;
    }
    
    public void ensamblarJuguete() throws InterruptedException {
        llave.lock();
        try {
            if (b1 == 0) {
                A.await();
            }
            System.out.println("ENSAMBLANDO JUGUETE...");
            Thread.sleep(2000);
            b1 = 0;
            b2 = 1;
            B.signal();
        } finally {
            llave.unlock();
        }
    }
    
    public void instalarJuguete() throws InterruptedException {
        llave.lock();
        try {
            if (b2 == 0) {
                B.await();
            }
            System.out.println("INSTALANDO JUGUETE...");
            Thread.sleep(2000);
            b2 = 0;
            b3 = 1;
            C.signal();
        } finally {
            llave.unlock();
        }
    }
    
    public void verificarJuguete() throws InterruptedException {
        llave.lock();
        try {
            if (b3 == 0) {
                C.await();
            }
            System.out.println("VERIFICANDO JUGUETE...");
            Thread.sleep(2000);
            System.out.println("--------------------");
            System.out.println("-ENTREGANDO JUGUETE-");
            System.out.println("--------------------");
            Thread.sleep(2000);
            b3 = 0;
            b1 = 1;
            A.signal();
        } finally {
            llave.unlock();
        }
    }
}
