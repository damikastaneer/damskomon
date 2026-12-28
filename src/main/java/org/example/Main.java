package org.example;
import org.example.model.moves.Move;
import org.example.model.moves.PhysicalMove;
import org.example.pokemon.Pokemon;
import org.example.pokemon.PokemonType;
import java.util.List;


public class Main{
    public static void main(String[] args){
        Move move = new PhysicalMove("dongsong", List.of(PokemonType.ICE), 50, 50);
        Pokemon pokemon = new Pokemon("Dami", 100, List.of(PokemonType.FIRE, PokemonType.FLYING), List.of(move));

        System.out.println(pokemon);
    }
}