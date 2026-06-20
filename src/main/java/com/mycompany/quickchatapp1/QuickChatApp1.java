/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchatapp1;

/**
 *
 * @author Student
 */
import java.util.ArrayList;
import java.util.Scanner;

public class QuickChatApp1 {
    // 3 arrays as required - storing message details together
    static ArrayList<String> sentMessages = new ArrayList<>();
    static ArrayList<String> disregardedMessages = new ArrayList<>();
    static ArrayList<String> storedMessages = new ArrayList<>();

    static int messageCount = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== QUICKCHAT MENU =====");
            System.out.println("a. Send Message");
            System.out.println("b. Disregard Message");
            System.out.println("c. Store Message");
            System.out.println("d. View Sent Messages");
            System.out.println("e. View Disregarded Messages");
            System.out.println("f. Stored Messages"); // <-- This is the one lecturer wants
            System.out.println("g. Exit");
            System.out.print("Choose option: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch(choice) {
                case 1: sendMessage(); break;
                case 2: disregardMessage(); break;
                case 3: storeMessage(); break;
                case 4: viewArray(sentMessages, "Sent"); break;
                case 5: viewArray(disregardedMessages, "Disregarded"); break;
                case 6: displayStoredMessages(); break; // Shows sender + recipient
                case 7: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid option");
            }
        } while(choice!= 7);
    }

    // Generate simple Hash + ID for each message
    public static String generateMessageHash(String sender, String recipient, String message){
        int hashCode = (sender +recipient+message).hashCode();
        return "CHK" + Math.abs(hashCode)+":ID:"+ messageCount;
    }
 public static void sendMessage() {
    System.out.print("Enter sender cell number with international code e.g. +27...: ");
    String sender = sc.nextLine();
    System.out.print("Enter recipient cell number with international code e.g. +27...: ");
    String recipient = sc.nextLine();
    System.out.print("Enter message: ");
    String msg = sc.nextLine();

    String hash = generateMessageHash(sender, recipient, msg);
    String fullMsg = "ID: " + messageCount + " | Hash: " + hash + " | From: " + sender + " | To: " + recipient + " | Msg: " + msg;

    sentMessages.add(fullMsg);
    System.out.println("Message Sent! " + hash);
}

public static void disregardMessage() {
    System.out.print("Enter sender cell number with international code e.g. +27...: ");
    String sender = sc.nextLine();
    System.out.print("Enter recipient cell number with international code e.g. +27...: ");
    String recipient = sc.nextLine();
    System.out.print("Enter message: ");
    String msg = sc.nextLine();

    String hash = generateMessageHash(sender, recipient, msg);
    String fullMsg = "ID: " + messageCount + " | Hash: " + hash + " | From: " + sender + " | To: " + recipient + " | Msg: " + msg;

    disregardedMessages.add(fullMsg);
    System.out.println("Message Disregarded! " + hash);
}

public static void storeMessage() {
    System.out.print("Enter sender cell number with international code e.g. +27...: ");
    String sender = sc.nextLine();
    System.out.print("Enter recipient cell number with international code e.g. +27...: ");
    String recipient = sc.nextLine();
    System.out.print("Enter message: ");
    String msg = sc.nextLine();

    String hash = generateMessageHash(sender, recipient, msg);
    String fullMsg = "ID: " + messageCount + " | Hash: " + hash + " | From: " + sender + " | To: " + recipient + " | Msg: " + msg;

    storedMessages.add(fullMsg);
    System.out.println("Message Stored! " + hash);
}
// For testing only - bypasses Scanner input
public static void storeMessageForTest(String sender, String recipient, String msg) {
    String hash = generateMessageHash(sender, recipient, msg);
    String fullMsg = "ID: " + messageCount + " | Hash: " + hash + " | From: " + sender + " | To: " + recipient + " | Msg: " + msg;
    storedMessages.add(fullMsg);
}

public static void sendMessageForTest(String sender, String recipient, String msg) {
    String hash = generateMessageHash(sender, recipient, msg);
    String fullMsg = "ID: " + messageCount + " | Hash: " + hash + " | From: " + sender + " | To: " + recipient + " | Msg: " + msg;
    sentMessages.add(fullMsg);
}
   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

    // Lecturer requirement: Display sender + recipient of all Stored messages
    public static void displayStoredMessages() {
        System.out.println("\n===== STORED MESSAGES REPORT =====");
        if(storedMessages.isEmpty()) {
            System.out.println("No stored messages yet.");
            return;
        }
        for(String m : storedMessages) {
            // Extract just sender + recipient for clean display
            String[] parts = m.split(" \\| ");
            System.out.println(parts[2] + " | " + parts[3]); // From + To
            System.out.println(m); // Full details with Hash + ID
            System.out.println("-------------------------");
        }
    }

    public static void viewArray(ArrayList<String> arr, String type) {
        System.out.println("\n===== " + type.toUpperCase() + " MESSAGES =====");
        if(arr.isEmpty()) System.out.println("No " + type.toLowerCase() + " messages.");
        else arr.forEach(System.out::println);
    }
}
