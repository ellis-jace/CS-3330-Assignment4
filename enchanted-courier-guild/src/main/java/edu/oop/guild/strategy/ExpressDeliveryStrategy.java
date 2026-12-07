package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public class ExpressDeliveryStrategy implements DeliveryCostStrategy {

	// Override estimateCoins method 
	@Override
	public int estimateCoins(DeliveryRequest request) {
		
		// If delivery is not fragile, multiply request weight by 2 and add to request distance multiplied by 4, then add 25
		if(!request.isFragile()) {
			return (2*request.getWeightKg() + 4*request.getDistanceLeagues()) + 25;
		}
		// If delivery is fragile, add 10 coins to the cost 
		else {
			return (2*request.getWeightKg() + 4*request.getDistanceLeagues()) + 35;
		}
	}
}
