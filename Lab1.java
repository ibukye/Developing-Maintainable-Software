
class Bicycle {
    private int gear;
    private int speed;
    private boolean lightOn;

    public Bicycle(int gear, int speed, boolean lightOn) {
        this.gear = gear; this.speed = speed; this.lightOn = lightOn;
    }
    public void switchLight() { lightOn = !lightOn; }
    public void currentState() { System.out.println("Speed: "+speed+", gear: "+gear+", light-state: "+lightOn); }
}


class MountainBike extends Bicycle {
    private boolean frontSuspension;
    private boolean rearSuspension;

    public MountainBike(boolean front, boolean rear) {
        super(0, 20, true);
        this.frontSuspension=front; this.rearSuspension=rear;
    }

    public boolean isFullSuspension() {
        if (frontSuspension && rearSuspension) { return true; }
        else { return false; }
    }

}


public class Lab1 {
    public static void main(String[] args) {
        Bicycle bike1 = new Bicycle(3, 100, true);
        Bicycle bike2 = new Bicycle(0, 0, false);
        bike1.currentState();
        bike2.currentState();

        MountainBike mbike1 = new MountainBike(true, true);
        MountainBike mbike2 = new MountainBike(false, false);
        System.out.println(mbike1.isFullSuspension());
        System.out.println(mbike2.isFullSuspension());

    }
}
