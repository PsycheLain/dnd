package api.dnd.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Item {

    @NotBlank(message = "The item name can't be Empty or Null")
    private String name;

    @Min(value = 1, message = "The item quantity can't be lower than 1")
    private long quantity;

    @NotBlank(message = "The item type can't be Empty or Null")
    private String type;

    @NotBlank(message = "The item description can't be Empty or Null")
    private String description;

}
