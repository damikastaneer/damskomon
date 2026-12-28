package org.example.model.moves;

import org.example.pokemon.PokemonType;

import java.util.List;

public class PhysicalMove extends Move{
    public PhysicalMove(String name, List<PokemonType> types, int accuracy, int power){
        super(name, types, accuracy, power);
    }

    @Override
    public String toString(){
        return "PhysicalMove{" +
                "name='" + getName() + "}";
    }
}
