/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package btvnb3;

/**
 *
 * @author Hiep Phuong
 */
public class BTVNB3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     Pet p1=new Pet("Minh" , 10 , 20.3);
     Dog p2= new Dog("Nick", 10 , 30);
     Pet p3= new Dog("John", 20,50.0);
     Pet p4= new Cat("Meo",10,12.5);
     Cat p5=new Cat("Mi",6,10);
        p3.speak();
        p2.fetchBall();
        p4.speak();
        p5.chaseMouse();
        
    }
    
}
