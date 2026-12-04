package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public class StandardDeliveryStrategy implements DeliveryCostStrategy {

	// Override estimateCoins method
	@Override
	public int estimateCoins(DeliveryRequest request) {
		
		// If delivery is not fragile, return the weight and distance multiplied by 3 and added together
		if(!request.isFragile()) {
			return 3*request.getDistanceLeagues() + 3*request.getWeightKg();
		}
		// If delivery is fragile, add 5 to the cost
		else {
			return (3*request.getDistanceLeagues() + 3*request.getWeightKg()) + 5; 
		}
	}
}
