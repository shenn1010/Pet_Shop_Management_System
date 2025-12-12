/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PetShop;

/**
 *
 * @author Admin
 */
import java.util.Scanner;
import java.io.Console;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static PetDataService petService = new PetDataService();
    static CustomerDataService customerService = new CustomerDataService();
    static TransactionDataService transactionService = new TransactionDataService();
    
    static String ownerUser = "owner";
    static String ownerPass = "1234";
    static int transactionCount = 1;

    public static void main(String[] args) {
        while (true) {
            try {
                System.out.println("\n===============================================");
                System.out.println("      WELCOME TO PET SHOP MANANGEMENT SYSTEM ");
                System.out.println("\n===============================================");
                System.out.println("1. Owner Login");
                System.out.println("2. Customer Register");
                System.out.println("3. Customer Log in");
                System.out.println("4. Exit");
                System.out.print("Choose: ");
                
                int ch = Integer.parseInt(sc.nextLine());
                
                if (ch == 1) ownerLogin();
                else if (ch == 2) customerRegister();
                else if (ch == 3) customerLogin();
                else if (ch == 4){
                    System.out.println("System Closed");
                    System.exit(0);
                } else {
                    System.out.println("Invalid Choice!");
                }
                
            } catch (Exception e){
                System.out.println("ERROR: Input must be Number only!");
            }
        }      
    }   
    
    
    static void ownerLogin(){
        System.out.print("Username: ");
        String username = sc.nextLine();
        
        String password = readPassword("Password: ");
        
        if (username.equals(ownerUser)&& password.equals(ownerPass)){
            ownerMenu();
        }else {
            System.out.println("Invalid Owner Login!");
        }
    }
    
    static void ownerMenu(){
        while (true){
            try{
                Scanner sc = new Scanner(System.in);
                
                System.out.println("\n===============================================");
                System.out.println("                 OWNER MENU                      ");
                System.out.println("\n===============================================");
                System.out.println("1. Add Pet");
                System.out.println("2. Update Pet");
                System.out.println("3. Delete Pet");
                System.out.println("4. View Customer");
                System.out.println("5. View Transaction");
                System.out.println("6. Logout");
                System.out.print("Choose: ");
                
                int ch = Integer.parseInt(sc.nextLine());
                
                if (ch == 1) addPet();
                else if (ch == 2) updatePet();
                else if (ch == 3) deletePet();
                else if (ch == 4) customerService.listCustomers();
                else if (ch == 5) transactionService.listTransactions();
                else if (ch == 6) return;
                else System.out.println("Invalid Choice!");
            }catch (Exception e) {
                System.out.println("ERROR: Numbers only!");
            }
        }
    }
    
    static void addPet(){
        try{
           System.out.print("Pet ID: ");
           String petId = sc.nextLine();
           System.out.print("Name: ");
           String name = sc.nextLine();
           System.out.print("Type: ");
           String type = sc.nextLine();
           System.out.print("Breed: ");
           String breed = sc.nextLine();
           System.out.print("Price: ");
           double price = Double.parseDouble(sc.nextLine());
           petService.addPet(new Pet(petId,name,type,breed,price));
           System.out.println("PET ADDED SUCCESSFULLY!");
        } catch(Exception e) {
            System.out.println("ERROR: Invalid Pet Input!");
        }
    }
    
    static void updatePet(){
       System.out.print("Enter Pet ID: ");
       String id = sc.nextLine();
       Pet p = petService.getPet(id);
       
       if (p != null){
          try {
              System.out.print("New Name: ");
              p.name = sc.nextLine();
              System.out.print("New price: ");
              p.price = Double.parseDouble(sc.nextLine());
              System.out.println("PET UPDATED!");
            }catch (Exception e){
                 System.out.println("ERROR UPDATING PET!");
            }
        }else {
            System.out.println("Pet Not Found!") ;
        }    
    }
    
    static void deletePet(){
        System.out.print("Enter ID: ");
        String id = sc.nextLine();
        petService.deletePet(id);
        System.out.println("PET DELETED!");
    }
    
    static void customerRegister(){
        try{
            System.out.print("ID: ");
            String customerId = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Contact: ");
            String contact = sc.nextLine();
            
            String password = readPassword("Password: ");
            
            customerService.register(new Customer(customerId, name, contact, password));
            System.out.println("REGISTRATION SUCCESSFULL!");
            
        }catch (Exception e){
            System.out.println("ERROR: REGISTRATON FAILES!");
        }
    }
    
    static void customerLogin(){
        System.out.print("ID: ");
        String customerId = sc.nextLine();
        String password = readPassword("Password: ");
        
        Customer c = customerService.login(customerId, password);
        if (c != null) customerMenu(c);
        else System.out.println("Invalid Login!");
    }
    
    static void customerMenu(Customer cust){
        while (true){
            try {
                System.out.println("\n===============================================");
                System.out.println("               CUSTOMER MENU                     ");
                System.out.println("\n===============================================");
                System.out.println("1. View Pets");
                System.out.println("2. Buy Pet");
                System.out.println("3. Adopt Pet");
                System.out.println("4. Logout");
                System.out.print("Choose: ");
                
                int ch =Integer.parseInt(sc.nextLine());
                
                if (ch == 1) petService.listPets();
                else if (ch == 2) transact(cust, "sold");
                else if (ch == 3) transact(cust, "Adopt");
                else if (ch == 4) return;
                else System.out.println("Invalid Choice!");
                
            }catch (Exception e){
                System.out.println("ERROR: INVALID INPUT!");
            }
        }
    }
    
    static void transact(Customer c, String type){
        System.out.print("Enter Pet ID: ");
        String id = sc.nextLine();
        Pet p = petService.getPet(id);
        
        if (p != null && p.available){
            p.available = false;
            if (type.equals("Sold")) p.sold = true;
            else p.adopted = true;
            
            String tid = "T00" + transactionCount++;
            transactionService.addTransaction(new Transaction(tid, p.petId, c.customerId, type));
            
            System.out.println("TRANSACTION SUCCESSFULL!");
            
        }else {
            System.out.println("Pet Not Available!");
        }
    }
    
    static String readPassword(String message){
        Console console = System.console();
        if (console != null){
            char[] pass = console.readPassword(message);
            return new String(pass);
            
        }else{
            System.out.print(message);
            return sc.nextLine();
        }
    }
}
