package edu.oop.guild.service;

import java.util.Objects;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.strategy.DeliveryCostStrategy;

public class DeliveryPlanner {
	
	private RealmFactory factory; 
	private DeliveryCostStrategy strategy; 
	private GuildLog log; 

	public DeliveryPlanner(RealmFactory factory, DeliveryCostStrategy strategy, GuildLog log) {
		
		this.factory = Objects.requireNonNull(factory); 
		this.strategy = Objects.requireNonNull(strategy); 
		this.log = Objects.requireNonNull(log); 
		
	}
	
	public DeliveryPlan plan(DeliveryRequest request) {
		
		Objects.requireNonNull(request);

        Creature courier = factory.createCourier();
        if (!courier.canCarry(request)) {
            throw new IllegalStateException("Courier cannot carry this package.");
        }

        int price = strategy.estimateCoins(request);
        PackageType type = request.getPackageType();
    
        PackageSeal seal = factory.createSeal();
        String sealedLabel = seal.apply(type.label() + " to " + request.getDestinationRealm().displayName());
        		
        DeliveryPlan plan = new DeliveryPlan(request, courier, sealedLabel, price);

        log.record(plan.summary());

        return plan;
        
    }
	
}
