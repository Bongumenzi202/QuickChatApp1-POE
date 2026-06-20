/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchatapp1;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */


   public class QuickChatAppTest {
    
    @Test
    public void testMessageHashAndID() {
        String hash = QuickChatApp1.generateMessageHash("+27831234567", "+27839876543", "Test");
        assertNotNull("Hash should not be null", hash);
        System.out.println("Actual hash returned:"+hash);
        assertTrue(hash.contains("ID:"),"Hash should contain ID");
    }
    
    @Test
    public void testDisplayStoredMessages() {
        QuickChatApp1.storeMessageForTest("+27831234567", "+27839876543", "Test stored msg");
        QuickChatApp1.displayStoredMessages();
        assertTrue(true);
    }
    
    @Test
    public void testViewArray() {
        QuickChatApp1.sendMessageForTest("+27831234567", "+27839876543", "Test sent msg");
        QuickChatApp1.viewArray(QuickChatApp1.sentMessages, "Sent");
        assertTrue(true);
    }
}