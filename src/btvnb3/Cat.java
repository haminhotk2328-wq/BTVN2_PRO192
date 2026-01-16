/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package btvnb3;

/**
 *
 * @author Hiep Phuong
 */
public class Cat extends Pet {

    public Cat(String name, int age, double weight) {
        super(name, age, weight);
    }

    @Override
    public void speak(){
        System.out.print("Cat is meowing");
    }
    public void chaseMouse(){
        System.out.print("Cat is chasing a mouse!");
        
    }
    
}
