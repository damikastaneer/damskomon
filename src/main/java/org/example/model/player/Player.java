package org.example.pokemon;

import org.example.pokemon.Pokemon;

import java.util.ArrayList;
import java.util.List;

public class Player{
    private String name;
    private List<Pokemon> team;
    private String badges;
    private String statistics;


    public Player(String name, List<Pokemon> team){
        this.name = name;
        this.team = new ArrayList<>(team);
    }
}