package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public class ExpressDeliveryStrategy implements DeliveryCostStrategy {

	// Override estimateCoins method 
	@Override
	public int estimateCoins(DeliveryRequest request) {
		
		// If delivery is not fragile, multiply request weight by 5 and add to request distance multiplied by 8
		if(!request.isFragile()) {
			return 5*request.getWeightKg() + 8*request.getDistanceLeagues();
		}
		// If delivery is fragile, add 10 coins to the cost 
		else {
			return (5*request.getWeightKg() + 8*request.getDistanceLeagues()) + 10;
		}
	}
}
