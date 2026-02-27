public class Generator implements Runnable {
    private final Simulation sim;

    public Generator(Simulation sim) {
        this.sim = sim;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) { 
            try {
                Thread.sleep(5);       
                sim.generate10();     
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}