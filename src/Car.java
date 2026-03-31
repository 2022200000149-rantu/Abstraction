public class Car implements CarInterface {


    @Override
    public void horn() {
        IO.println("Beep Beep");
    }

    @Override
    public boolean refill(double fuelAmount) {
        return false;
    }

    @Override
    public void run(int time) {

    }
    public void stop(){

    }
}
