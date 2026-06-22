package com.igire.Social.Media.Platform.controller;

import com.igire.Social.Media.Platform.dtos.AuthorResponse;
import com.igire.Social.Media.Platform.dtos.CreateAuthorRequest;
import com.igire.Social.Media.Platform.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @PostMapping
    public AuthorResponse createAuthor(@RequestBody CreateAuthorRequest request) {
        return authorService.createAuthor(request);
    }

    @GetMapping("/{id}")
    public AuthorResponse getAuthorById(@PathVariable Long id) {
        return authorService.getAuthorById(id);
    }

    @GetMapping("/username/{username}")
    public AuthorResponse getAuthorByUsername(@PathVariable String username) {
        return authorService.getAuthorByUsername(username);
    }

    @GetMapping("/email/{email}")
    public AuthorResponse getAuthorByEmail(@PathVariable String email) {
        return authorService.getAuthorByEmail(email);
    }

    @GetMapping
    public List<AuthorResponse> getAllAuthors() {
        return authorService.getAllAuthors();
    }

    @GetMapping("/period")
    public List<AuthorResponse> getAuthorsByPeriod(@RequestParam String start, @RequestParam String end) {
        LocalDateTime startDate = LocalDateTime.parse(start);
        LocalDateTime endDate = LocalDateTime.parse(end);
        return authorService.getAuthorsByPeriod(startDate, endDate);
    }

    @PutMapping("/{id}/bio")
    public AuthorResponse updateAuthorBio(@PathVariable Long id, @RequestParam String bio) {
        return authorService.updateAuthorBio(id, bio);
    }

    @PutMapping("/{id}/profile")
    public AuthorResponse updateAuthorProfile(@PathVariable Long id, @RequestBody CreateAuthorRequest request) {
        return authorService.updateAuthorProfile(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteAuthor(@PathVariable Long id) {
        return authorService.deleteAuthor(id);
    }
}

