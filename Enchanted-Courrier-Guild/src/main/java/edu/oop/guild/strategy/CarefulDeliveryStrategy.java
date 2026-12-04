package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;

public class CarefulDeliveryStrategy implements DeliveryCostStrategy {
	
	// Override estimateCoins method 
	@Override 
	public int estimateCoins(DeliveryRequest request) {
		
		// If package type is FOOD, multiply request weight and distance by 7 and add together 
		if(request.getPackageType() == PackageType.FOOD) {
			return 7*request.getWeightKg() + 7*request.getDistanceLeagues();
		}
		// If package type is POTION, add five to the equation
		else if(request.getPackageType() == PackageType.POTION) {
			return (7*request.getWeightKg() + 7*request.getDistanceLeagues()) + 5;
		}
		// If package type is ARTIFACT, multiply weight and distance by 10, add together, then add 5
		else {
			return (10*request.getWeightKg() + 10*request.getDistanceLeagues()) + 5;
		}
	}
}
