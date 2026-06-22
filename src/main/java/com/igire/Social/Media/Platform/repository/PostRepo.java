package com.igire.Social.Media.Platform.repository;

import com.igire.Social.Media.Platform.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PostRepo extends JpaRepository<Post, Long> {

    List<Post> findByCreatedById(Long authorId);

    List<Post> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

    void deleteByCreatedById(Long authorId);
}
