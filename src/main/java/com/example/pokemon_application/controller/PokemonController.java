package com.example.pokemon_application.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.pokemon_application.entity.Pokemon;
import com.example.pokemon_application.service.PokemonService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController // Indicamos que esta Clase es un controlador
@RequestMapping("/pokemon") // para mapear una solucitud HTTP
public class PokemonController {

    @Autowired
    private PokemonService pokemonService;

    @GetMapping("/getAllPokemons")
    public List<Pokemon> getAllPokemons() {
        return pokemonService.findAllPokemons();
    }

    @GetMapping("/getPokemon/{pokemonId}") // en la ruta HTTP pasamos el parametro que queremos mapear
    public Pokemon getPokemon(@PathVariable Long pokemonId) { // "@PathVariable" recoge un valor que viene en la URL
        return pokemonService.findPokemmonById(pokemonId);
    }

    @PostMapping("/savePokemon")
    public Pokemon savePokemon(@RequestBody Pokemon pokemon) { // "@RequestBody" recoge datos que envía en la HTTP
        return pokemonService.savePokemon(pokemon);
    }

    @PutMapping("/updatePokemon/{pokemonId}") // "@PutMapping" normalmente se utiliza para actualizar un recurso que ya
                                              // existe
    public Pokemon updatePokemon(@PathVariable Long pokemonId, @RequestBody Pokemon pokemon) {
        return pokemonService.updatePokemon(pokemonId, pokemon);
    }

    @DeleteMapping("/deletePokemon/{pokemonId}")
    public String deletePokemon(@PathVariable Long pokemonId) {
        pokemonService.deletePokemon(pokemonId);
        return "Pokemon eliminado";
    }

}
