public class Test {

    public static void main(String[] args) {
        Microwave micro = new Microwave();
        micro.turnOn();
        micro.setPowerLevel(5);
        micro.setTimer(60);
        micro.start(); // should display at what power level and how long cooking
    }
}
