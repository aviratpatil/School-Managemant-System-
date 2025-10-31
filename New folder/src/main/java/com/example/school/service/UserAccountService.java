package com.example.school.service;

import com.example.school.model.UserAccount;
import com.example.school.repository.UserAccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class UserAccountService {
    private final UserAccountRepository userAccountRepository;

    public UserAccountService(UserAccountRepository userAccountRepository) {
        this.userAccountRepository = userAccountRepository;
    }

    public List<UserAccount> getAll() { return userAccountRepository.findAll(); }
    public UserAccount getById(Long id) { return userAccountRepository.findById(id).orElseThrow(() -> new NoSuchElementException("User not found: " + id)); }
    public UserAccount create(UserAccount u) { return userAccountRepository.save(u); }
    public UserAccount update(Long id, UserAccount updated) {
        UserAccount existing = getById(id);
        existing.setUsername(updated.getUsername());
        existing.setPassword(updated.getPassword());
        existing.setRole(updated.getRole());
        return userAccountRepository.save(existing);
    }
    public void delete(Long id) { userAccountRepository.deleteById(id); }
}


