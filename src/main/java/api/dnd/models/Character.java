package api.dnd.models;

import java.util.List;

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
    private String race;
    private String level;
    private String characterClass;
    private String background;
    private String alignment;
    private List<Stats> stats;
    private List<Skills> skills;
    private List<Item> inventory;

}
