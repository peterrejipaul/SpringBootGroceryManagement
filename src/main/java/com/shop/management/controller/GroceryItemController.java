package com.shop.management.controller;

import com.shop.management.entity.GroceryItem;
import com.shop.management.service.GroceryItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/items")
public class GroceryItemController {

    private final GroceryItemService service;

    public GroceryItemController(GroceryItemService service) {
        this.service = service;
    }

    @GetMapping
    public List<GroceryItem> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public GroceryItem get(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    public ResponseEntity<GroceryItem> create(@RequestBody GroceryItem g) {
        GroceryItem created = service.create(g);
        return ResponseEntity.created(URI.create("/api/items/" + created.getId()))
                             .body(created);
    }

    @PutMapping("/{id}")
    public GroceryItem update(@PathVariable Long id, @RequestBody GroceryItem g) {
        return service.update(id, g);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}