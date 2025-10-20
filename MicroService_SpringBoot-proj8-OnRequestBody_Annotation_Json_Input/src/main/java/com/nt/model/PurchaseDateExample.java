package com.nt.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PurchaseDateExample {
    public static void main(String[] args) {
        // Get current date and time
        LocalDateTime now = LocalDateTime.now();
        
        // Format the date-time as per requirement
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String purchaseDate = now.format(formatter);
        
        // Print the purchase date
        System.out.println("Purchase Date: " + purchaseDate);
    }
}
