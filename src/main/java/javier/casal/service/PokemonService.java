package javier.casal.service;

import javier.casal.model.Adestrador;
import javier.casal.repository.AdestradorRepository;
import javier.casal.model.Pokemon;
import javier.casal.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PokemonService {

    @Autowired
    private PokemonRepository pokemonRepository;

    @Autowired
    private AdestradorRepository adestradorRepository;

    public PokemonService(PokemonRepository pokemonRepository,
                          AdestradorRepository adestradorRepository) {
        this.pokemonRepository = pokemonRepository;
        this.adestradorRepository = adestradorRepository;
    }

    public Pokemon upsert(Pokemon pokemon) {
        return pokemonRepository.save(pokemon);
    }

    public List<Pokemon> listPokemons() {
        return pokemonRepository.findAll();
    }

    public Optional<Pokemon> getPokemonById(String id) {
        return pokemonRepository.findById(id);
    }

    public void deletePokemon(String id) {
        pokemonRepository.deleteById(id);
    }

    public Adestrador upsert(Adestrador adestrador) {
        return adestradorRepository.save(adestrador);
    }

    public List<Adestrador> listAdestradores() {
        return adestradorRepository.findAll();
    }

    public Optional<Adestrador> getAdestradorById(String id) {
        return adestradorRepository.findById(id);
    }

    public void deleteAdestrador(String id) {
        adestradorRepository.deleteById(id);
    }
}
