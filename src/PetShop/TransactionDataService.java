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

public class TransactionDataService {
    
    ArrayList<Transaction> transactions = new ArrayList<>();
    
    public void addTransaction(Transaction t){
        transactions.add(t);
    }
    
    public void listTransactions(){
        System.out.println("\nTRANSACTIONS");
        for (Transaction t : transactions){
            System.out.println(t.transId + " " + t.petId + " " + t.customerId + " " + t.type);
        }
    }
}
