package org.example.cafeapi.service;

import org.example.cafeapi.dto.MenuItemDto;
import org.example.cafeapi.model.MenuItem;

import java.util.List;

public interface MenuItemService {

    MenuItem create(MenuItemDto dto);

    List<MenuItem> getAll();

    MenuItem getById(Long id);

    void delete(Long id);
}
