/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehicles;

/**
 *
 * @author INFINIX
 */

class OuterClass {
    int x = 10;

}

public class Main {
    public static void main(String[] args) {
        OuterClass myOuter = new OuterClass();
        InnerClass myInner = new InnerClass(myOuter);
        System.out.println(myInner.y + myOuter.x);
    }
}


