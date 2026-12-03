package com.ua.autoparts.web;
import com.ua.autoparts.domain.Part;
import com.ua.autoparts.service.PartService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/parts")
public class PartController {
    private final PartService service;
    public PartController(PartService service) { this.service = service; }
    @GetMapping
    public List<Part> getAll(@RequestParam(required = false) String category) { return service.findAll(category); }
    @GetMapping("/page")
    public PageDto page(org.springframework.data.domain.Pageable pageable) {
        var page = service.findPage(pageable);
        return new PageDto(page.getContent(), page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages());
    }
    @GetMapping("/{id}")
    public Part getOne(@PathVariable Long id) { return service.findById(id); }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Part create(@Valid @RequestBody PartRequest request) { return service.create(request); }
    @PutMapping("/{id}")
    public Part update(@PathVariable Long id, @Valid @RequestBody PartRequest request) { return service.update(id, request); }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
