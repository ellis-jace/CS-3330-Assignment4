package edu.oop.guild.notification;

public class LegacyOwlScroll {

    public String dispatchScroll(String recipient, String message) {
    	
    	if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Invalid recipient.");
        }

        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Invalid message.");
        }
    	
        return "Owl scroll sent to " + recipient + ": " + message;
        
    }
    
}