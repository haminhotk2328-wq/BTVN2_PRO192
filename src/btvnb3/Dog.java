/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btvnb3;

/**
 *
 * @author Hiep Phuong
 */
public class Dog extends Pet {

    public Dog(String name, int age, double weight) {
        super(name, age, weight);
    }
     
    @Override
    public void speak(){
        System.out.print("Dog is barking");
        
    }
    public void fetchBall(){
        System.out.print("Dog is fetching the ball!");
        
    }
    
    
    
}
