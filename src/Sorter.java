public class Sorter implements Runnable {
    private final Simulation sim;

    public Sorter(Simulation sim) {
        this.sim = sim;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) { 
            try {
                Thread.sleep(5);       
                sim.sort10();          
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
