public class Appliance {


    private boolean isOn;


    public Appliance() {
        this.isOn = false;
    }

    public boolean isOn() {
        return isOn;
    }

    public void setOn(boolean on) {
        this.isOn = on;
    }

    public void turnOn() {
        isOn = true;
        System.out.println("The appliance is ON.");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("The appliance is OFF.");
    }
}
