package api.dnd.models;

import java.util.List;

import api.dnd.enums.Alignment;
import api.dnd.enums.Background;
import api.dnd.enums.CharacterClass;
import api.dnd.enums.Race;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Character {

    private String username;
    private String name;
    private Race race;
    private Long level;
    private CharacterClass characterClass;
    private Background background;
    private Alignment alignment;
    private List<Stats> stats;
    private List<Skills> skills;
    private List<Item> inventory;

}
