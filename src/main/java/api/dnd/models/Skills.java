package api.dnd.models;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class Skills {

    //Strength
    @Min(value = -5, message = "The athletics modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The athletics modifier value of skill can't be higher than 10")
    private long athletics = 0;

    //Dexterity
    @Min(value = -5, message = "The stealth modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The stealth modifier value of skill can't be higher than 10")
    private long stealth = 0;
    
    @Min(value = -5, message = "The sleightOfHand modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The sleightOfHand modifier value of skill can't be higher than 10")
    private long sleightOfHand = 0;
    
    @Min(value = -5, message = "The acrobatics modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The acrobatics modifier value of skill can't be higher than 10")
    private long acrobatics = 0;

    //Intelligence
    @Min(value = -5, message = "The arcana modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The arcana modifier value of skill can't be higher than 10")
    private long arcana = 0;
    
    @Min(value = -5, message = "The history modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The history modifier value of skill can't be higher than 10")
    private long history = 0;
    
    @Min(value = -5, message = "The investigation modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The investigation modifier value of skill can't be higher than 10")
    private long investigation = 0;

    @Min(value = -5, message = "The religion modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The religion modifier value of skill can't be higher than 10")
    private long religion = 0;
    
    @Min(value = -5, message = "The nature modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The nature modifier value of skill can't be higher than 10")
    private long nature = 0;

    //Charisma
    @Min(value = -5, message = "The deception modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The deception modifier value of skill can't be higher than 10")
    private long deception = 0;

    @Min(value = -5, message = "The presuation modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The presuation modifier value of skill can't be higher than 10")
    private long persuasion = 0;

    @Min(value = -5, message = "The intimidation modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The intimidation modifier value of skill can't be higher than 10")
    private long intimidation = 0;

    @Min(value = -5, message = "The performance modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The performance modifier value of skill can't be higher than 10")
    private long performance = 0;

    //Wisdom
    @Min(value = -5, message = "The insight modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The insight modifier value of skill can't be higher than 10")
    private long insight = 0;

    @Min(value = -5, message = "The medicine modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The medicine modifier value of skill can't be higher than 10")
    private long medicine = 0;

    @Min(value = -5, message = "The perception modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The perception modifier value of skill can't be higher than 10")
    private long perception = 0;

    @Min(value = -5, message = "The survival modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The survival modifier value of skill can't be higher than 10")
    private long survival = 0;

    @Min(value = -5, message = "The animalHandeling modifier value of skill can't be lower than 5")
    @Max(value = 10, message = "The animalHandeling modifier value of skill can't be higher than 10")
    private long animalHandling = 0;

}
