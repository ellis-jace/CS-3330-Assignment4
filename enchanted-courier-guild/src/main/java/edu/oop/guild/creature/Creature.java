package edu.oop.guild.creature;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.RealmType;

public abstract class Creature {

	// Define super class fields 
	private String name; 
	private int carryingCapacityKg; 
	private RealmType nativeRealm; 
	
	// Class constructor 
	public Creature(String name, int carryingCapacityKg, RealmType nativeRealm) {
		this.name = name; 
		this.carryingCapacityKg = carryingCapacityKg; 
		this.nativeRealm = nativeRealm; 
	}
	
	// Getter methods 
	public String name() {
		return this.name; 
	}
	
	public int carryingCapacityKg() {
		return this.carryingCapacityKg; 
	}
	
	public RealmType nativeRealm() {
		return this.nativeRealm;
	}
	
	// canCarry method 
	public boolean canCarry(DeliveryRequest request) {
		
		// Check that DeliveryRequest is not null
		if(request == null) {
			throw new NullPointerException("Request cannot be null."); 
		}
		
		// If request's weight in Kg is less than or equal to a creature's carrying capacity in Kg and
		// the destination realm matches the creature's native realm, return true. 
		if((request.getWeightKg() <= this.carryingCapacityKg()) && (request.getDestinationRealm() == this.nativeRealm())) {
			return true;
		}
		else {
			return false;
		}
	}
}
