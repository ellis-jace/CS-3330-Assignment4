package edu.oop.guild.factory;

import java.util.Objects;

import edu.oop.guild.model.RealmType;

public class RealmFactoryProvider {

    public RealmFactory forRealm(RealmType realmType) {
    	
        Objects.requireNonNull(realmType);

        return switch (realmType) {
            case SKY -> new SkyRealmFactory();
            case UNDERGROUND -> new UndergroundRealmFactory();
        };
        
    }
}