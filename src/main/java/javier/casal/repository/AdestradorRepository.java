package javier.casal.repository;

import javier.casal.model.Adestrador;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdestradorRepository extends MongoRepository<Adestrador, String> {
}