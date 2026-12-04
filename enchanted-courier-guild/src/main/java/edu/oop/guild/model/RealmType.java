package edu.oop.guild.model;

public enum RealmType {
	// Define enums for Realm type with names
	SKY("Sky Kingdom"), 
	UNDERGROUND("Underground Market");
	
	// Define private name field and constructor 
	private final String name; 
	
	private RealmType(String name) {
		this.name = name; 
	}
	
	// displayName method to get RealmType name
	public String displayName() {
		return this.name; 
	}
}
