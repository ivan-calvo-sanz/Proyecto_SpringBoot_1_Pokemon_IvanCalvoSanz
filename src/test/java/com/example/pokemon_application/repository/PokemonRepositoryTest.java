package com.example.pokemon_application.repository;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.pokemon_application.entity.Pokemon;

@SpringBootTest // indicamos que va a ser una Clase de pruebas
public class PokemonRepositoryTest {

    @Autowired // inyectamos el repositorio
    private PokemonRepository pokemonRepository;

    @Test // indicamos que es un metodo de testeo
    // metodo que guarda un Pokemon
    public void guardarPokemon() {
        // genero un pokemon de la entidad Pokemon que se ha declado mediante el patrón
        // de diseño builder()
        Pokemon pokemon = Pokemon.builder()
                .nombre("Bulbasaur")
                .tipo("planta")
                .ataque(118)
                .defensa(111)
                .build();

        // metodo save de JPA
        pokemonRepository.save(pokemon);
    }

    @Test
    public void getAllPokemons() {
        System.out.println("========== INICIO TEST ==========");
        List<Pokemon> pokemonList = pokemonRepository.getAllPokemons();
        System.out.println("Número de Pokémon: " + pokemonList.size());
        pokemonList.forEach(p -> System.out.println("POKEMON: " + p));
        System.out.println("========== FIN TEST ==========");
    }
}
