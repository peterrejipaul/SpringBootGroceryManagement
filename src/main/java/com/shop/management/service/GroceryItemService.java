package com.shop.management.service;

import com.shop.management.entity.GroceryItem;
import com.shop.management.exception.ResourceNotFoundException;
import com.shop.management.repository.GroceryItemRepository;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class GroceryItemService {
private final GroceryItemRepository repo;
public GroceryItemService(GroceryItemRepository repo) { this.repo = repo; }
public GroceryItem create(GroceryItem g) { return repo.save(g); }
public GroceryItem get(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("GroceryItem", id)); }
public List<GroceryItem> list() { return repo.findAll(); }
public GroceryItem update(Long id, GroceryItem updated) {
GroceryItem g = get(id);
g.setName(updated.getName()); g.setCategory(updated.getCategory()); g.setPrice(updated.getPrice()); g.setQuantity(updated.getQuantity());
return repo.save(g);
}
public void delete(Long id) { repo.delete(get(id)); }
}