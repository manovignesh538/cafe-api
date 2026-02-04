package org.example.cafeapi.dto;

import org.example.cafeapi.model.DrinkType;
import java.util.List;

public class MenuItemDto {

    private String name;
    private String description;
    private Double price;
    private List<String> availableServSize;
    private DrinkType drinkType;
    private Integer calories;

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Double getPrice() {
        return price;
    }

    public List<String> getAvailableServSize() {
        return availableServSize;
    }

    public DrinkType getDrinkType() {
        return drinkType;
    }

    public Integer getCalories() {
        return calories;
    }
}
