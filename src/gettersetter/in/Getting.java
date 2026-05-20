package gettersetter.in;

import static java.awt.Color.red;

public class Getting {
    public static void main(String[] args) {
        Car car= new Car("red","Bmw",5000);
        car.setColor("yellow" );
        System.out.printf("%s %s",car.getColor(),car.getModel());
    }
}
