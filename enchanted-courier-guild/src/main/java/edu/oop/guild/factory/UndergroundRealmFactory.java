package edu.oop.guild.factory;

import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.seal.GlowStoneSeal;
import edu.oop.guild.creature.Creature;
import edu.oop.guild.creature.TunnelMole;

public class UndergroundRealmFactory implements RealmFactory {

    public UndergroundRealmFactory() {
    }

    @Override
    public Creature createCourier() {
        return new TunnelMole();
    }
    
    @Override
    public PackageSeal createSeal() {
    	return new GlowStoneSeal();
    }
    
}