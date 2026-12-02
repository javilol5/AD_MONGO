package javier.casal.controller;

import io.swagger.v3.oas.annotations.Operation;
import javier.casal.model.Adestrador;
import javier.casal.model.Pokemon;
import javier.casal.repository.AdestradorRepository;
import javier.casal.repository.PokemonRepository;
import javier.casal.service.PokemonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(RestExample.MAPPING)
public class RestExample {

    public static final String MAPPING = "";

    private final PokemonRepository pokemonRepository;
    private final AdestradorRepository adestradorRepository;
    private final PokemonService pokemonService;

    public RestExample(PokemonRepository pokemonRepository,
                       AdestradorRepository adestradorRepository,
                       PokemonService pokemonService) {
        this.pokemonRepository = pokemonRepository;
        this.adestradorRepository = adestradorRepository;
        this.pokemonService = pokemonService;
    }

    @Operation(summary = "Crear un Pokemon")
    @PostMapping("/pokemons")
    public Pokemon crearPokemon(@RequestBody Pokemon pokemon) {
        return pokemonService.upsert(pokemon);
    }

    @Operation(summary = "Obter todos os Pokemon")
    @GetMapping("/pokemons")
    public List<Pokemon> obterPokemons() {
        return pokemonService.listPokemons();
    }

    @Operation(summary = "Obter Pokemon por ID")
    @GetMapping("/pokemons/{id}")
    public ResponseEntity<Pokemon> obterPokemonPorId(@PathVariable String id) {
        return pokemonService.getPokemonById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar un Pokemon")
    @PutMapping("/pokemons/{id}")
    public ResponseEntity<Pokemon> actualizarPokemon(@PathVariable String id, @RequestBody Pokemon datos) {
        return pokemonService.getPokemonById(id)
                .map(pokemon -> {
                    pokemon.setNome(datos.getNome());
                    pokemon.setTipo(datos.getTipo());
                    pokemon.setNivel(datos.getNivel());
                    pokemon.setHabilidades(datos.getHabilidades());
                    return ResponseEntity.ok(pokemonService.upsert(pokemon));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar un Pokemon")
    @DeleteMapping("/pokemons/{id}")
    public ResponseEntity<Void> eliminarPokemon(@PathVariable String id) {
        if (pokemonRepository.existsById(id)) {
            pokemonService.deletePokemon(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Crear un Adestrador")
    @PostMapping("/adestradores")
    public Adestrador crearAdestrador(@RequestBody Adestrador adestrador) {
        return pokemonService.upsert(adestrador);
    }

    @Operation(summary = "Obter todos os Adestradores")
    @GetMapping("/adestradores")
    public List<Adestrador> obterAdestradores() {
        return pokemonService.listAdestradores();
    }

    @Operation(summary = "Obter Adestrador por ID")
    @GetMapping("/adestradores/{id}")
    public ResponseEntity<Adestrador> obterAdestradorPorId(@PathVariable String id) {
        return pokemonService.getAdestradorById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar un Adestrador")
    @PutMapping("/adestradores/{id}")
    public ResponseEntity<Adestrador> actualizarAdestrador(@PathVariable String id,
                                                           @RequestBody Adestrador datos) {
        return pokemonService.getAdestradorById(id)
                .map(adestrador -> {
                    adestrador.setNome(datos.getNome());
                    adestrador.setIdade(datos.getIdade());
                    adestrador.setCidade(datos.getCidade());
                    return ResponseEntity.ok(pokemonService.upsert(adestrador));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar un Adestrador")
    @DeleteMapping("/adestradores/{id}")
    public ResponseEntity<Void> eliminarAdestrador(@PathVariable String id) {
        if (adestradorRepository.existsById(id)) {
            pokemonService.deleteAdestrador(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}