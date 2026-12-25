package org.example;
import org.example.pokemon.Pokemon;
import org.example.pokemon.PokemonType;
import java.util.List;


public class Main{
    public static void main(String[] args){
        Pokemon pokemon = new Pokemon("Dami", 100, List.of(PokemonType.FIRE, PokemonType.FLYING));

        System.out.println(pokemon);
    }
}