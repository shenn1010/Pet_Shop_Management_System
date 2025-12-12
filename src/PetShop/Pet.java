/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PetShop;

/**
 *
 * @author Admin
 */
 public class Pet {
    String petId;
    String name;
    String type;
    String breed;
    double price;
    boolean available = true;
    boolean sold = false;
    boolean adopted = false;

    public Pet(String petId, String name, String type, String breed, double price) {
        this.petId = petId;
        this.name = name;
        this.type = type;
        this.breed = breed;
        this.price = price;
    }

    

    
    
} 




