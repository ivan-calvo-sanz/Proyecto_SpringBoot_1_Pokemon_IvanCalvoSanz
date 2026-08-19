package com.example.pokemon_application.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.pokemon_application.entity.Pokemon;
import com.example.pokemon_application.repository.PokemonRepository;

@Service
public class PokemonService {

    @Autowired // Inyeccion de dependencia del repositorio PokemonRepository
    private PokemonRepository pokemonRepository;

    public List<Pokemon> findAllPokemons() { // METODO devuelve una lista con todos los Pokemons existentes en la bbdd
        return pokemonRepository.findAll();
    }

    public Pokemon findPokemmonById(Long pokemonId) { // METODO que devuelve un Pokemon que coincide con ese id
        // Optional clase de Java se utiliza para representar un valor que puede existir
        // o no existir orElseThrow() lanza una excepción si no existe
        Optional<Pokemon> pokemonOptional = pokemonRepository.findById(pokemonId);
        return pokemonOptional.orElseThrow();
    };

    public Pokemon savePokemon(Pokemon pokemon) { // METODO que guarda un Pokemon
        return pokemonRepository.save(pokemon);
    };

    public Pokemon updatePokemon(Long pokemonId, Pokemon pokemon) { // METODO actualiza un Pokemon existente en la bbdd
        Optional<Pokemon> pokemonOptional = pokemonRepository.findById(pokemonId);
        // el Optional devuelve un Optional tenemos que convertirlo en un Objeto Pokemon
        Pokemon pokemonBD = pokemonOptional.orElseThrow();
        pokemonBD.setNombre(pokemon.getNombre());
        pokemonBD.setTipo(pokemon.getTipo());
        pokemonBD.setAtaque(pokemon.getAtaque());
        pokemonBD.setDefensa(pokemon.getDefensa());
        return pokemonRepository.save(pokemonBD);

    };

    public void deletePokemon(Long pokemonId) { // METODO borra un Pokemon de la bbdd
        pokemonRepository.deleteById(pokemonId);
    };

}
