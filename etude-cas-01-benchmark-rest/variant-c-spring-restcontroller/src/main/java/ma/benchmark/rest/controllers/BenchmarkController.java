package ma.benchmark.rest.controllers;

import ma.benchmark.rest.entities.Category;
import ma.benchmark.rest.entities.Item;
import ma.benchmark.rest.repositories.CategoryRepository;
import ma.benchmark.rest.repositories.ItemRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class BenchmarkController {
    private final CategoryRepository categoryRepository;
    private final ItemRepository itemRepository;

    public BenchmarkController(CategoryRepository categoryRepository, ItemRepository itemRepository) {
        this.categoryRepository = categoryRepository;
        this.itemRepository = itemRepository;
    }

    @GetMapping("/categories")
    public Page<Category> getCategories(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "50") int size) {
        return categoryRepository.findAll(PageRequest.of(page, size));
    }

    @GetMapping("/categories/{id}")
    public ResponseEntity<Category> getCategory(@PathVariable Long id) {
        return categoryRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/categories")
    public Category createCategory(@RequestBody Category category) {
        return categoryRepository.save(category);
    }

    @PutMapping("/categories/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id, @RequestBody Category body) {
        return categoryRepository.findById(id).map(c -> {
            c.setCode(body.getCode());
            c.setName(body.getName());
            return ResponseEntity.ok(categoryRepository.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/categories/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/categories/{id}/items")
    public Page<Item> getCategoryItems(@PathVariable Long id,
                                       @RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "50") int size) {
        return itemRepository.findByCategoryId(id, PageRequest.of(page, size));
    }

    @GetMapping("/items")
    public Page<Item> getItems(@RequestParam(required = false) Long categoryId,
                               @RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "50") int size) {
        if (categoryId != null) {
            return itemRepository.findByCategoryId(categoryId, PageRequest.of(page, size));
        }
        return itemRepository.findAll(PageRequest.of(page, size));
    }

    @GetMapping("/items/{id}")
    public ResponseEntity<Item> getItem(@PathVariable Long id) {
        return itemRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/items")
    public Item createItem(@RequestBody Item item) {
        return itemRepository.save(item);
    }

    @PutMapping("/items/{id}")
    public ResponseEntity<Item> updateItem(@PathVariable Long id, @RequestBody Item body) {
        return itemRepository.findById(id).map(i -> {
            i.setSku(body.getSku());
            i.setName(body.getName());
            i.setPrice(body.getPrice());
            i.setStock(body.getStock());
            return ResponseEntity.ok(itemRepository.save(i));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        itemRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
