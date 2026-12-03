/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehicles;

/**
 *
 * @author INFINIX
 */

public class BicycleMain {
    public static void main(String args[]) {
        Bicycle Bike = new Bicycle(10, 20, 1);
        System.out.println("We have a new bicycle wth speed = " + Bike.bacaKecepatan() 
                + ", cadence = " + Bike.getCadence() 
                + ", gear = " + Bike.getGear());
    }
}
