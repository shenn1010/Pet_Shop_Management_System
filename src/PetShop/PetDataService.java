/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PetShop;

/**
 *
 * @author Admin
 */
import java.util.ArrayList;

public class PetDataService {
    ArrayList<Pet> pets = new ArrayList<>();

    public void addPet(Pet p) { 
        pets.add(p);}
    
    public Pet getPet(String id){
        for (Pet p : pets){
            if (p.petId.equalsIgnoreCase(id)){
                return p;
            }
        }
        return null;
    }
    
    public void deletePet(String id){
        Pet p = getPet(id);
        if (p != null) pets.remove(p);
    }
    
    public void listPets(){
        System.out.println("\n ID NAME TYPE BREED PRICE");
        for (Pet p : pets){
            System.out.println(p.petId + " " + p.name + " " + p.type + " " + p.breed + " " + p.price);
        }
    }
}

    

