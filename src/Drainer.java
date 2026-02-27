public class Drainer implements Runnable {
    private final Simulation sim;

    public Drainer(Simulation sim) {
        this.sim = sim;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) { 
            try {
                Thread.sleep(5);      
                sim.drain();           
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}