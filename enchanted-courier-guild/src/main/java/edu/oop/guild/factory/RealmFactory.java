package edu.oop.guild.factory;

import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.creature.Creature;

public interface RealmFactory {

	Creature createCourier();
    PackageSeal createSeal();
    
}