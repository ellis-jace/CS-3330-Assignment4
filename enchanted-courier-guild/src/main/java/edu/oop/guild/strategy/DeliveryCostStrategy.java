package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

public interface DeliveryCostStrategy {

	// estimateCoins interface method 
	public int estimateCoins(DeliveryRequest request); 
}
