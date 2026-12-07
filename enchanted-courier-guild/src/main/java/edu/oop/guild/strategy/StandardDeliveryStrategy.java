package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public class StandardDeliveryStrategy implements DeliveryCostStrategy {

	// Override estimateCoins method
	@Override
	public int estimateCoins(DeliveryRequest request) {
		
		// If delivery is not fragile, return the weight multiplied by 3 and distance multiplied by 2 added together, then add 3
		if(!request.isFragile()) {
			return (3*request.getDistanceLeagues() + 2*request.getWeightKg()) + 3;
		}
		// If delivery is fragile, add 5 to the cost
		else {
			return (3*request.getDistanceLeagues() + 2*request.getWeightKg()) + 8; 
		}
	}
}
