public class Microwave extends Appliance {


    private int powerLevel;
    private int timer;

    public Microwave() {
        super();
        this.powerLevel = 1;
        this.timer = 0;
    }

    // Getter
    public int getPowerLevel() {
        return powerLevel;
    }

    public int getTimer() {
        return timer;
    }

    public void setPowerLevel(int powerLevel) {
        if (powerLevel >= 1 && powerLevel <= 6) {
            this.powerLevel = powerLevel;
        } else {
            System.out.println("Invalid power level. Choose between 1 and 6.");
        }
    }

    public void setTimer(int timer) {
        if (timer >= 0) {
            this.timer = timer;
        } else {
            System.out.println("Timer cannot be negative.");
        }
    }

    public void start() {
        if (!isOn()) {
            System.out.println("Microwave is OFF. Please turn it on first.");
        } else if (timer == 0) {
            System.out.println("Timer is not set.");
        } else {
            System.out.println("Microwave is cooking at power level "
                    + powerLevel + " for " + timer + " seconds.");
        }
    }
}
