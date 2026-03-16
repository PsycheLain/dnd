package api.dnd.services;

import api.dnd.models.Character;

public interface CharacterService {

    Character createCharacter(Character character);
    Character getCharacter(String id);
    Character updateCharacter(String id, Character character);
    void deleteCharacter(String id);

}
