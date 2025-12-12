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

public class CustomerDataService {
    
    ArrayList<Customer> customers = new ArrayList<>();
    
    public void register(Customer c){
        customers.add(c);
    }
    
    public Customer login(String id, String password){
        for (Customer c : customers){
            if (c.customerId.equals(id) && c.password.equals(password)){
                return c;
            }
        }
        return null;
    }
    
    public Customer getCustomerById(String customerId){
        for (Customer c : customers){
            if (c.customerId.equals(customerId)){
                return c;
            }
        }
        return null;
    }

    public void listCustomers(){
        System.out.println("\nCUSTOMER LIST");
        for (Customer c : customers){
            System.out.println(c.customerId + " " + c.name + " " + c.contact);
        }
    }
}
