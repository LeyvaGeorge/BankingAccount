public class Test {
    class Vehicle {
        String engine;
        int speed;
        Vehicle(String engine, int speed) {
            this.engine = engine;
            this.speed = speed;
        }
    }
    class Car extends Vehicle {
        int wheels;
        int doors;
        Car(String engine, int speed, int wheels, int doors) {
            super(engine, speed);
            this.wheels = wheels;
            this.doors = doors;
        }
    }
    class Plane extends Vehicle {
        int wingsSpan;
        int CruisingSpeed;
        Plane(String engine, int speed, int wingsSpan, int CruisingSpeed) {
            super(engine, speed);
            this.wingsSpan = wingsSpan;
            this.CruisingSpeed = CruisingSpeed;
        }
    }
}
