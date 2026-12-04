package edu.oop.guild.model;

import java.util.Objects;

import edu.oop.guild.creature.Creature;

public class DeliveryPlan {

	// Define class fields 
	private DeliveryRequest request; 
	private Creature courier; 
	private String sealedLabel; 
	private int priceInCoins; 
	
	// Class constructor 
	public DeliveryPlan(DeliveryRequest request, Creature courier, String sealedLabel, int priceInCoins) {
		
		// Validate that request is not null
		this.request = Objects.requireNonNull(request, "Request cannot be null.");
		
		// Validate that courier is not null 
		this.courier = Objects.requireNonNull(courier, "Courrier cannot be null.");
		
		// Validate that sealed label is not null 
		this.sealedLabel = Objects.requireNonNull(sealedLabel, "Sealed label cannot be null.");
		
		// Validate that price in coins is not negative or null
		if(priceInCoins < 0) {
			throw new IllegalArgumentException("Price cannot be negative.");
		}
		else {
			this.priceInCoins = Objects.requireNonNull(priceInCoins, "Price cannot be null.");
		}
	}
	
	// Getter methods 
	public DeliveryRequest getRequest() {
		return this.request;
	}
	
	public Creature getCourier() {
		return this.courier;
	}
	
	public String getSealedLabel() {
		return this.sealedLabel;
	}
	
	public int getPriceInCoins() {
		return this.priceInCoins; 
	}
	
	// summary method 
	public String summary() {
		return this.getCourier().name() + " delivers " + this.getSealedLabel() + " for " + this.getPriceInCoins() + " coins.";
	}
}
