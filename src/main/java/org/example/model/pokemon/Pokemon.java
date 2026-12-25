package org.example.pokemon;
import java.util.ArrayList;
import java.util.List;

public class Pokemon{
    private String name;
    private int health;
    private List<PokemonType> types;
    private List<PokemonStats> stats;

    public Pokemon(String name, int health, List<PokemonType> types){
        this.name = name;
        this.health = health;
        this.types = new ArrayList<>(types);
        this.stats = new ArrayList<>();
    }

    public String getName(){
        return name;
    }
    public int getHealth(){
        return health;
    }
    public List<PokemonType> getTypes() {
        return List.copyOf(types);
    }
    public List<PokemonStats> getStats() {
        return List.copyOf(stats);
    }

    @Override
    public String toString() {
        return "Pokemon{" +
                "name='" + name + '\'' +
                ", health=" + health +
                ", type=" + types +
                ", stats=" + stats +
                '}';
    }
}