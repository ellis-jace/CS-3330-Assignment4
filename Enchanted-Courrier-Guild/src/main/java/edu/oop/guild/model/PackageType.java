package edu.oop.guild.model;

public enum PackageType {
	// Define enums for Package type with labels 
	FOOD("Snack crate"), 
	POTION("Potion case"), 
	ARTIFACT("Ancient artifact");
	
	// Define private label field and constructor 
	private final String label; 
	
	private PackageType(String label) {
		this.label = label; 
	}
	
	// Getter method for PackageType label 
	public String label() {
		return this.label;
	}
}
