package com.example.school.controller;

import com.example.school.model.Mark;
import com.example.school.service.MarkService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/marks")
@CrossOrigin(origins = "*")
public class MarkController {
    private final MarkService markService;

    public MarkController(MarkService markService) { this.markService = markService; }

    @GetMapping public List<Mark> getAll(){ return markService.getAll(); }
    @GetMapping("/{id}") public Mark getById(@PathVariable Long id){ return markService.getById(id); }
    @PostMapping public ResponseEntity<Mark> create(@Valid @RequestBody Mark m){ Mark created = markService.create(m); return ResponseEntity.created(URI.create("/api/marks/"+created.getId())).body(created);} 
    @PutMapping("/{id}") public Mark update(@PathVariable Long id, @Valid @RequestBody Mark m){ return markService.update(id,m);} 
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ markService.delete(id); return ResponseEntity.noContent().build(); }
}


