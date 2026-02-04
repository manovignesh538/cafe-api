package org.example.cafeapi.controller;

import jakarta.validation.Valid;
import org.example.cafeapi.dto.MenuItemDto;
import org.example.cafeapi.exception.ItemNotFoundException;
import org.example.cafeapi.model.MenuItem;
import org.example.cafeapi.service.MenuItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuItemController {

    private final MenuItemService service;

    public MenuItemController(MenuItemService service) {
        this.service = service;
    }

    // POST /api/menu
    @PostMapping
    public MenuItem create(@Valid @RequestBody MenuItemDto dto) {
        return service.create(dto);
    }

    // GET /api/menu
    @GetMapping
    public List<MenuItem> getAll() {
        return service.getAll();
    }

    // GET /api/menu/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getById(id));
        } catch (ItemNotFoundException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }
    }

    // DELETE /api/menu/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.ok("Menu item deleted successfully");
        } catch (ItemNotFoundException ex) {
            return ResponseEntity.status(404).body(ex.getMessage());
        }
    }
}
