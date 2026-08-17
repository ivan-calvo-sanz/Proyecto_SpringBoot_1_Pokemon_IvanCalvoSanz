package com.example.pokemon_application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.example.pokemon_application.entity.Pokemon;

@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, Long> {
    // "JpaRepository <Pokemon, Long>" Jpa necesita dos argumentos, el primero es la
    // entidad el segundo es el tipo de dato de la llave primaria

    // METODO ESPECIFICO
    // es un metodo sin utilizar JpaRepository
    @Query(" SELECT P FROM Pokemon P ")
    public List<Pokemon> getAllPokemons();

}
