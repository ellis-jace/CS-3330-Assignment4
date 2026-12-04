package edu.oop.guild.model;

import java.util.Objects;

public class DeliveryRequest {

	// Define class fields 
	private PackageType packageType; 
	private int weightKg; 
	private int distanceLeagues; 
	private RealmType destinationRealm; 
	private boolean fragile;
	
	// Class constructor 
	public DeliveryRequest(PackageType packageType, int weightKg, int distanceLeagues, RealmType destinationRealm, boolean fragile) {
		
		// Validate that package type is not null
		this.packageType = Objects.requireNonNull(packageType, "Package type cannot be null."); 
		
		// Validate that weight is greater than 0 and not null
		if(this.weightKg <= 0) {
			throw new IllegalArgumentException("Weight must be greater than 0.");
		}
		else {
			this.weightKg = Objects.requireNonNull(weightKg, "Weight cannot be null.");
		}
		
		// Validate that distance leagues are greater than 0 and not null
		if(this.distanceLeagues <= 0) {
			throw new IllegalArgumentException("Distance must be greater than 0.");
		}
		else {
			this.distanceLeagues = Objects.requireNonNull(distanceLeagues, "Distance cannot be null");
		}
		
		// Validate that destination realm is not null
		this.destinationRealm = Objects.requireNonNull(destinationRealm); 
		
		this.fragile = fragile; 
	}
	
	// Getter methods
	public PackageType getPackageType() {
		return this.packageType;
	}
	
	public int getWeightKg() {
		return this.weightKg;
	}
	
	public int getDistanceLeagues() {
		return this.distanceLeagues; 
	}
	
	public RealmType getDestinationRealm() {
		return this.destinationRealm;
	}
	
	public boolean isFragile() {
		return this.fragile; 
	}
	
}
