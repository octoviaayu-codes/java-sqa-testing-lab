package tests;

import vehicles.*;
import org.junit.*;
import static org.junit.Assert.*;

public class CarTest {

  @Test
  public void test_applyBrake() {
    System.out.println("Test Car applyBrake method ...");
    Car car = new Car(10, 40, 2);
    assertEquals(car.getGear(), 2);
    assertEquals(car.getSpeed(), 40);
    assertEquals(car.getCadence(), 10);

    // testing setter
    car.setGear(3);
    car.setSpeed(60);
    car.setCadence(15);
    assertEquals(car.getGear(), 3);
    assertEquals(car.getSpeed(), 60);
    assertEquals(car.getCadence(), 15);

    // testing applyBrake
    car.applyBrake(15);
    assertEquals(car.getSpeed(), 45);
  }

  @Test
  public void test_speedUp() {
    System.out.println("Test Car speedUp method ...");
    Car car = new Car(10, 40, 2);
    car.speedUp(20);
    assertEquals(car.getSpeed(), 60);
  }

  @Test
  public void test_park() {
    System.out.println("Test Car park method ...");
    Car car = new Car(10, 40, 2);
    car.park();
    assertEquals(car.getSpeed(), 0);
    assertEquals(car.getCadence(), 0);
    assertEquals(car.getGear(), 0);
  }
}

