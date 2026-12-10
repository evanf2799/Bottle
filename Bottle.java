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
        if (this.amount - amtToRemove < this.capacity * 0.25) fill();
        else this.amount = this.amount - amtToRemove;
        return this.amount;
    }
    public double getAmount() {
        return this.amount;
    }
    public double getCapacity() {
        return this.capacity;
    }
}