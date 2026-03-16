package api.dnd.services;

import org.springframework.stereotype.Service;

import api.dnd.errors.CustomExceptions.CharacterAlreadyExistsException;
import api.dnd.models.Character;
import api.dnd.repositories.CharacterRepository;

@Service
public class CharacterServiceImpl implements CharacterService {

    private final CharacterRepository characterRepository;
    
    public CharacterServiceImpl(CharacterRepository characterRepository) {
        this.characterRepository = characterRepository;
    }

    @Override
    public Character createCharacter(Character character) {
        if (characterRepository.findByName(character.getName()) != null) {
            throw new CharacterAlreadyExistsException("Character with name '" + character.getName() + "' already exists.");
        }
        return characterRepository.save(character);
    }

    @Override
    public Character getCharacter(String id) {
        return characterRepository.findById(id).orElse(null);
    }

    @Override
    public Character updateCharacter(String id, Character character) {
        return characterRepository.findById(id)
                .map(existingCharacter -> {
                    existingCharacter.setName(character.getName());
                    existingCharacter.setRace(character.getRace());
                    existingCharacter.setLevel(character.getLevel());
                    existingCharacter.setCharacterClass(character.getCharacterClass());
                    existingCharacter.setBackground(character.getBackground());
                    existingCharacter.setAlignment(character.getAlignment());
                    existingCharacter.setStats(character.getStats());
                    existingCharacter.setSkills(character.getSkills());
                    existingCharacter.setInventory(character.getInventory());
                    return characterRepository.save(existingCharacter);
                })
                .orElse(null);
    }

    @Override
    public void deleteCharacter(String id) {
        characterRepository.findById(id)
                .ifPresent(existingCharacter -> characterRepository.delete(existingCharacter));
    }

}
