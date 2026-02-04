package org.example.cafeapi.service;

import org.example.cafeapi.dto.MenuItemDto;
import org.example.cafeapi.exception.ItemNotFoundException;
import org.example.cafeapi.model.MenuItem;
import org.example.cafeapi.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuItemServiceImpl implements MenuItemService {

    private final MenuItemRepository repository;

    public MenuItemServiceImpl(MenuItemRepository repository) {
        this.repository = repository;
    }

    @Override
    public MenuItem create(MenuItemDto dto) {
        MenuItem item = new MenuItem();
        item.setName(dto.getName());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());
        item.setAvailableServSize(dto.getAvailableServSize());
        item.setDrinkType(dto.getDrinkType());
        item.setCalories(dto.getCalories());

        return repository.save(item);
    }

    @Override
    public List<MenuItem> getAll() {
        return repository.findAll();
    }

    @Override
    public MenuItem getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ItemNotFoundException("Menu item not found with id " + id));
    }

    @Override
    public void delete(Long id) {
        MenuItem item = getById(id);
        repository.delete(item);
    }
}
