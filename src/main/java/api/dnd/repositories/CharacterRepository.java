package api.dnd.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import api.dnd.models.Character;

@Repository
public interface CharacterRepository extends MongoRepository<Character, String> {

    Character findByName(String name);

}
