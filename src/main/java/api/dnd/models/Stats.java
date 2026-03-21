package api.dnd.models;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class Stats {

    @Min(value = 8, message = "The strength value can't be lower than 8")
    @Max(value = 25, message = "The strength value can't be higher than 25")
    private long strength;

    @Min(value = 8, message = "The dexterity value can't be lower than 8")
    @Max(value = 25, message = "The dexterity value can't be higher than 25")
    private long dexterity;

    @Min(value = 8, message = "The constitution value can't be lower than 8")
    @Max(value = 25, message = "The constitution value can't be higher than 25")
    private long constitution;

    @Min(value = 8, message = "The intelligence value can't be lower than 8")
    @Max(value = 25, message = "The intelligence value can't be higher than 25")
    private long intelligence;

    @Min(value = 8, message = "The wisdom value can't be lower than 8")
    @Max(value = 25, message = "The wisdom value can't be higher than 25")
    private long wisdom;

    @Min(value = 8, message = "The charisma value can't be lower than 8")
    @Max(value = 25, message = "The charisma value can't be higher than 25")
    private long charisma;

}
