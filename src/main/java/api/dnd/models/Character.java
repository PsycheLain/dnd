package api.dnd.models;

import java.util.List;

import api.dnd.enums.Alignment;
import api.dnd.enums.Background;
import api.dnd.enums.CharacterClass;
import api.dnd.enums.Race;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Character {

    @NotBlank(message = "The character username can't be Empty or Null")
    private String username;

    @NotBlank(message = "The name can't be Empty or Null")
    private String name;

    @NotBlank(message = "The character race can't be Empty or Null")
    private Race race;

    @Min(value = 1, message = "The character Lvl can't be lower than 1")
    @Max(value = 20, message = "The character Lvl can't be higher than 20")
    private long level;

    @NotBlank(message = "The character class can't be Empty or Null")
    private CharacterClass characterClass;

    @NotBlank(message = "The character background can't be Empty or Null")
    private Background background;

    @NotBlank(message = "The character alignment can't be Empty or Null")
    private Alignment alignment;
    
    private List<Stats> stats;
    private List<Skills> skills;
    private List<Item> inventory;

}
