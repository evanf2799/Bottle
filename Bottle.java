public class Bottle {
    private double capacity;
    private double amount;
    public Bottle(double capacity) {
        this.capacity = capacity;
        fill();
    }
    private void fill() {
        this.amount = this.capacity;
    }
    public double updateAmount(double amtToRemove) {
        
    }
}
