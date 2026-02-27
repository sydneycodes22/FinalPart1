import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Simulation {

    private final ArrayList<Integer> data = new ArrayList<>(10);

    private enum State { EMPTY, FILLED, SORTED }
    private State state = State.EMPTY;

    private final Random rng = new Random();

    public synchronized void print() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < data.size(); i++) {
            sb.append(data.get(i));
            if (i < data.size() - 1) sb.append(" ");
        }
        System.out.println(sb.toString());
    }

    public synchronized void generate10() throws InterruptedException {
        while (state != State.EMPTY) {
            wait();
        }

        data.clear(); 
        for (int i = 0; i < 10; i++) {
            data.add(rng.nextInt(100)); 
        }
        state = State.FILLED;

        print();       
        notifyAll();
    }

    public synchronized void sort10() throws InterruptedException {
        while (state != State.FILLED || data.size() != 10) {
            wait();
        }

        Collections.sort(data);
        state = State.SORTED;

        print();       
        notifyAll();
    }

    public synchronized void drain() throws InterruptedException {
        while (state != State.SORTED) {
            wait();
        }

        data.clear();
        state = State.EMPTY;

        print();      
        notifyAll();
    }

    public void runsim() {
        ExecutorService exec = Executors.newFixedThreadPool(3);

        exec.execute(new Generator(this));
        exec.execute(new Sorter(this));
        exec.execute(new Drainer(this));

        exec.shutdown();
        try {
            exec.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}