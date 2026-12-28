package org.example.model.moves;

import org.example.pokemon.PokemonType;

import java.util.ArrayList;
import java.util.List;

public abstract class Move{
    private String name;
    private List<PokemonType> types;
    private int accuracy;
    private int power;

    public Move(String name, List<PokemonType> types, int accuracy, int power){
        this.name = name;
        this.types = new ArrayList<>(types);
        this.accuracy = accuracy;
        this.power = power;
    }

    public String getName(){
        return name;
    }

    public List<PokemonType> getTypes() {
        return List.copyOf(types);
    }
    public int getAccuracy(){
        return accuracy;
    }

    public int getPower(){
        return power;
    }

    @Override
    public String toString(){
        return "Move{" +
                "name='" + name + '\'' +
                ", type=" + types +
                ", accuracy=" + accuracy +
                ", power=" + power +
                '}';
    }
}