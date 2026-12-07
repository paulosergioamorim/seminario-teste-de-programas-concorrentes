import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.locks.ReentrantLock;

/**
 * FactorySim (FS) - exemplo do Cap. 9 (Programas 9.1, 9.2 e 9.3).
 *
 * Uso:
 *   java FactorySim factory            (processo 1: fabrica, escuta na porta 4000)
 *   java FactorySim client <produtos>  (processo 0: cliente)
 *
 * Os comentarios /*nn*&#47; e //fN reproduzem os rotulos do livro: nn e o no do
 * GFCP e fN o grupo de primitivas (f0 conexao, f1 thread start/end,
 * f2 troca de mensagem, f3 barreira, f4 semaforo).
 *
 * Observacoes sobre esta transcricao:
 * - As classes Storage e Worker NAO aparecem no capitulo; foram escritas aqui
 *   com o minimo necessario para o codigo compilar e executar.
 * - O DEFEITO E INTENCIONAL: o acesso ao repositorio de materia-prima
 *   (Storage.decrement) nao e protegido. Quando produtos < 500, as duas threads
 *   da fabrica compartilham o mesmo Storage e ha condicao de disputa.
 */
public class FactorySim {

    public static void main(String[] args) throws Exception {
        if (args.length >= 1 && args[0].equals("factory")) {
            Factory.main();
        } else if (args.length >= 2 && args[0].equals("client")) {
            Client.main(new String[] {args[1]});
        } else {
            System.err.println("Uso: java FactorySim factory | client <produtos>");
        }
    }

    /**
     * Repositorio simples, sem sincronizacao (de proposito).
     * isEmpty usa quantity <= 0 (suposicao nossa) para o laco do worker terminar
     * mesmo quando a quantidade nao e multipla de 50.
     */
    static class Storage {
        private int quantity;

        Storage(int quantity) {
            this.quantity = quantity;
        }

        boolean isEmpty() {
            return quantity <= 0;
        }

        void decrement(int n) {
            quantity -= n; // nao atomico: regiao critica desprotegida
        }

        void increment(int n) {
            quantity += n;
        }

        int getQuantity() {
            return quantity;
        }
    }

    /**
     * Programa 9.1 - FS program - client process
     * main thread code, process 0, thread 0
     */
    static class Client {
        static void main(String[] args) throws IOException {
            /*00*/
            int numberOfProducts = Integer.parseInt(args[0]);
            /*00*/
            Socket s = new Socket("localhost", 4000); // f0 connection
            /*01*/
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            /*01*/
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));
            /*02*/
            out.println(numberOfProducts); // f2 block msg - sender node
            /*03*/
            String produced = in.readLine(); // f2 block msg - receiver node
            /*04*/
            System.out.println(produced);
            /*04*/
            s.close();
            /*05*/
        }
    }

    /**
     * Programa 9.2 - FS program - factory process
     * main thread code, process 1, thread 0
     */
    static class Factory {
        static void main() throws IOException, InterruptedException, BrokenBarrierException {
            /*00*/
            Socket s;
            PrintWriter out;
            /*00*/
            BufferedReader in;
            int amount;
            /*00*/
            ReentrantLock pLock = new ReentrantLock(); // f4 semaphore
            /*00*/
            CyclicBarrier start = new CyclicBarrier(2);
            /*00*/
            ServerSocket ss = new ServerSocket(4000);
            /*01*/
            while (true) {
                /*02*/
                s = ss.accept(); // f0 connection - virtual receiver node
                /*03*/
                in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                /*04*/
                out = new PrintWriter(s.getOutputStream(), true);
                /*04*/
                Storage matFactory, matWorker;
                /*04*/
                Storage products = new Storage(0);
                /*04*/
                Worker worker = new Worker();
                /*05*/
                amount = Integer.parseInt(in.readLine()); // f2 block msg
                /*06*/
                if (amount < 500) {
                    /*07*/
                    matFactory = new Storage(amount);
                    /*07*/
                    matWorker = matFactory;
                    /*07*/
                } else {
                    /*08*/
                    matFactory = new Storage(amount / 2 + amount % 2);
                    /*08*/
                    matWorker = new Storage(amount / 2);
                }
                /*09*/
                worker.setMaterial(matWorker);
                /*09*/
                worker.setProduct(products, pLock);
                /*09*/
                worker.setStartFlag(start);
                /*09*/
                Storage myMaterial = matFactory;
                /*10*/
                worker.start(); // f1 thread start
                /*11*/
                start.await(); // f3 barrier - sender/receiver node
                /*12*/
                boolean finished = false;
                /*13*/
                while (!finished) {
                    /*14*/
                    if (!myMaterial.isEmpty()) {
                        /*15*/
                        myMaterial.decrement(1); // acesso DESPROTEGIDO (defeito)
                        /*16*/
                        pLock.lock(); // f4 semaphore - wait node
                        /*17*/
                        products.increment(1);
                        /*18*/
                        pLock.unlock(); // f4 semaphore - post node
                        /*18*/
                    } else {
                        /*19*/
                        finished = true;
                        /*19*/
                    }
                    /*20*/
                }
                /*21*/
                worker.join(); // f1 thread end - virtual receiver node
                /*22*/
                out.println(products.getQuantity()); // f2 block msg
                /*23*/
                s.close();
                /*24*/
            }
            /*25*/
        }
    }

    /**
     * Programa 9.3 - FS program - factory process
     * worker thread code, process 1, thread 1
     */
    static class Worker extends Thread {
        private Storage material;
        private Storage products;
        private ReentrantLock pLock;
        private CyclicBarrier start;

        void setMaterial(Storage material) {
            this.material = material;
        }

        void setProduct(Storage products, ReentrantLock pLock) {
            this.products = products;
            this.pLock = pLock;
        }

        void setStartFlag(CyclicBarrier start) {
            this.start = start;
        }

        @Override
        public void run() {
            /*00*/
            /* virtual receive from Thread.start() */
            try {
                /*01*/
                start.await(); // f3 barrier - sender/receiver node
            } catch (InterruptedException | BrokenBarrierException e) {
                return;
            }
            /*02*/
            boolean finished = false;
            /*03*/
            while (!finished) {
                /*04*/
                /* def. and usage of material */
                /*05*/
                if (!material.isEmpty()) {
                    /*06*/
                    material.decrement(50); // acesso DESPROTEGIDO (defeito)
                    /*07*/
                    pLock.lock(); // f4 semaphore - wait node
                    /*08*/
                    products.increment(50);
                    /*09*/
                    pLock.unlock(); // f4 semaphore - post node
                    /*09*/
                } else {
                    /*10*/
                    finished = true;
                    /*10*/
                }
                /*11*/
            }
            /*12*/
            // f1 thread end - virtual sender node
            /*13*/
        }
    }
}
