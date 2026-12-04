package edu.oop.guild.seal;

public abstract class PackageSeal {

	// Define super class fields 
	private String symbol; 
	private int durability; 
	
	// Class constructor 
	public PackageSeal(String symbol, int durability) {
		this.symbol = symbol; 
		this.durability = durability; 
	}
	
	// Durability getter method
	public int durability() {
		return this.durability;
	}
	
	// Apply seal method  
	public String apply(String label) {
		
		// Throw exception if label is null
		if(label == null) {
			throw new NullPointerException("Label cannot be null.");
		}
		
		// Return sealed object
		return this.symbol +" "+ label +" "+ this.symbol;
	}
}
