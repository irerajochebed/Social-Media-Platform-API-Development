package com.igire.Social.Media.Platform.service;

import com.igire.Social.Media.Platform.dtos.AuthorResponse;
import com.igire.Social.Media.Platform.dtos.CreateAuthorRequest;
import com.igire.Social.Media.Platform.model.Author;
import com.igire.Social.Media.Platform.repository.AuthorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepo authorRepo;

    public AuthorResponse createAuthor(CreateAuthorRequest request) {
        if (authorRepo.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        
        if (authorRepo.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Author author = new Author();
        author.setFullName(request.getFullName());
        author.setUsername(request.getUsername());
        author.setEmail(request.getEmail());
        author.setCreatedAt(LocalDateTime.now());
        
        Author savedAuthor = authorRepo.save(author);
        
        return new AuthorResponse(
            "Author created successfully",
            savedAuthor.getFullName(),
            savedAuthor.getUsername(),
            savedAuthor.getEmail(),
            savedAuthor.getCreatedAt()
        );
    }

    public AuthorResponse getAuthorById(Long id) {
        Author author = authorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        
        return new AuthorResponse(
            "Author found",
            author.getFullName(),
            author.getUsername(),
            author.getEmail(),
            author.getCreatedAt()
        );
    }

    public AuthorResponse getAuthorByUsername(String username) {
        Author author = authorRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        
        return new AuthorResponse(
            "Author found",
            author.getFullName(),
            author.getUsername(),
            author.getEmail(),
            author.getCreatedAt()
        );
    }

    public AuthorResponse getAuthorByEmail(String email) {
        Author author = authorRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        
        return new AuthorResponse(
            "Author found",
            author.getFullName(),
            author.getUsername(),
            author.getEmail(),
            author.getCreatedAt()
        );
    }

    public List<AuthorResponse> getAllAuthors() {
        List<Author> authors = authorRepo.findAll();
        List<AuthorResponse> responses = new ArrayList<>();
        
        for (Author author : authors) {
            AuthorResponse response = new AuthorResponse(
                "Author found",
                author.getFullName(),
                author.getUsername(),
                author.getEmail(),
                author.getCreatedAt()
            );
            responses.add(response);
        }
        
        return responses;
    }

    public List<AuthorResponse> getAuthorsByPeriod(LocalDateTime start, LocalDateTime end) {
        List<Author> authors = authorRepo.findByCreatedAtBetween(start, end);
        List<AuthorResponse> responses = new ArrayList<>();
        
        for (Author author : authors) {
            AuthorResponse response = new AuthorResponse(
                "Author found",
                author.getFullName(),
                author.getUsername(),
                author.getEmail(),
                author.getCreatedAt()
            );
            responses.add(response);
        }
        
        return responses;
    }

    public AuthorResponse updateAuthorBio(Long id, String bio) {
        Author author = authorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        
        author.setBio(bio);
        Author updatedAuthor = authorRepo.save(author);
        
        return new AuthorResponse(
            "Bio updated successfully",
            updatedAuthor.getFullName(),
            updatedAuthor.getUsername(),
            updatedAuthor.getEmail(),
            updatedAuthor.getCreatedAt()
        );
    }

    public AuthorResponse updateAuthorProfile(Long id, CreateAuthorRequest request) {
        Author author = authorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        
        if (!author.getUsername().equals(request.getUsername()) && 
            authorRepo.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        
        if (!author.getEmail().equals(request.getEmail()) && 
            authorRepo.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        
        author.setFullName(request.getFullName());
        author.setUsername(request.getUsername());
        author.setEmail(request.getEmail());
        
        Author updatedAuthor = authorRepo.save(author);
        
        return new AuthorResponse(
            "Profile updated successfully",
            updatedAuthor.getFullName(),
            updatedAuthor.getUsername(),
            updatedAuthor.getEmail(),
            updatedAuthor.getCreatedAt()
        );
    }

    public String deleteAuthor(Long id) {
        if (!authorRepo.existsById(id)) {
            throw new RuntimeException("Author not found");
        }
        
        authorRepo.deleteById(id);
        return "Author deleted successfully";
    }
}
