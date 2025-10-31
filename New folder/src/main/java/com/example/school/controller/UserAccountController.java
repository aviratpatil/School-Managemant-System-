package com.example.school.controller;

import com.example.school.model.UserAccount;
import com.example.school.service.UserAccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "*")
public class UserAccountController {
    private final UserAccountService userAccountService;

    public UserAccountController(UserAccountService userAccountService) { this.userAccountService = userAccountService; }

    @GetMapping public List<UserAccount> getAll(){ return userAccountService.getAll(); }
    @GetMapping("/{id}") public UserAccount getById(@PathVariable Long id){ return userAccountService.getById(id); }
    @PostMapping public ResponseEntity<UserAccount> create(@Valid @RequestBody UserAccount u){ UserAccount created = userAccountService.create(u); return ResponseEntity.created(URI.create("/api/accounts/"+created.getId())).body(created);} 
    @PutMapping("/{id}") public UserAccount update(@PathVariable Long id, @Valid @RequestBody UserAccount u){ return userAccountService.update(id,u);} 
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ userAccountService.delete(id); return ResponseEntity.noContent().build(); }
}


