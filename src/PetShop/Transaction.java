/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PetShop;

/**
 *
 * @author Admin
 */
public class Transaction {
    String transId;
    String petId;
    String customerId;
    String type; 

    public Transaction(String transId, String petId, String customerId, String type) {
        this.transId = transId;
        this.petId = petId;
        this.customerId = customerId;
        this.type = type;
    }
}
