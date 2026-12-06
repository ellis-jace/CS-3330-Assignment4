package edu.oop.guild.factory;

import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.seal.SkyRibbonSeal;
import edu.oop.guild.creature.Creature;
import edu.oop.guild.creature.CloudDragon;

public class SkyRealmFactory implements RealmFactory {

    public SkyRealmFactory() {
    }

    @Override
    public Creature createCourier() {
        return new CloudDragon();
    }
    
    @Override
    public PackageSeal createSeal() {
    	return new SkyRibbonSeal();
    }
    
}
