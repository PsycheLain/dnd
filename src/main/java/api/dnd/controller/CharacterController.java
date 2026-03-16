package api.dnd.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import api.dnd.models.Character;
import api.dnd.services.CharacterServiceImpl;

@RestController
public class CharacterController {

    private final CharacterServiceImpl characterServiceImpl;

    public CharacterController(CharacterServiceImpl characterServiceImpl) {
        this.characterServiceImpl = characterServiceImpl;
    }

    @PostMapping("/characters")
    public ResponseEntity<Character> createCharacter(@RequestBody Character character) {
        Character createdCharacter = characterServiceImpl.createCharacter(character);
        return ResponseEntity.ok(createdCharacter);
    }

    @GetMapping("/characters/{id}")
    public ResponseEntity<?> getCharacter(@PathVariable String id) {
        var character = characterServiceImpl.getCharacter(id);
        if (character == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(character);
    }

    @PutMapping("/characters/{id}")
    public ResponseEntity<?> updateCharacter(@PathVariable String id, @RequestBody Character character) {
        var updatedCharacter = characterServiceImpl.updateCharacter(id, character);
        if (updatedCharacter == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedCharacter);
    }

    @DeleteMapping("/characters/{id}")
    public ResponseEntity<?> deleteCharacter(@PathVariable String id) {
        characterServiceImpl.deleteCharacter(id);
        return ResponseEntity.noContent().build();
    }

}
