package com.igire.Social.Media.Platform.repository;

import com.igire.Social.Media.Platform.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepo extends JpaRepository<Author, Long> {

    Optional<Author> findByUsername(String username);

    Optional<Author> findByEmail(String email);

    List<Author> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
