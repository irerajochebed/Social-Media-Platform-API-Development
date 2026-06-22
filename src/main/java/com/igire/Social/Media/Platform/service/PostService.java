package com.igire.Social.Media.Platform.service;

import com.igire.Social.Media.Platform.dtos.CreatePostRequest;
import com.igire.Social.Media.Platform.dtos.PostResponse;
import com.igire.Social.Media.Platform.model.Author;
import com.igire.Social.Media.Platform.model.Post;
import com.igire.Social.Media.Platform.repository.AuthorRepo;
import com.igire.Social.Media.Platform.repository.PostRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {

    @Autowired
    private PostRepo postRepo;
    
    @Autowired
    private AuthorRepo authorRepo;

    public PostResponse createPost(CreatePostRequest request) {
        Author author = authorRepo.findById(request.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found"));
        
        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setVisibility(request.getVisibility());
        post.setCreatedBy(author);
        post.setCreatedAt(LocalDateTime.now());
        
        Post savedPost = postRepo.save(post);
        
        return new PostResponse(
            "Post created successfully",
            savedPost.getTitle(),
            savedPost.getContent(),
            savedPost.getVisibility(),
            savedPost.getCreatedAt(),
            savedPost.getCreatedBy().getFullName()
        );
    }

    public List<PostResponse> getAllPosts() {
        List<Post> posts = postRepo.findAll();
        List<PostResponse> responses = new ArrayList<>();
        
        for (Post post : posts) {
            PostResponse response = new PostResponse(
                "Post found",
                post.getTitle(),
                post.getContent(),
                post.getVisibility(),
                post.getCreatedAt(),
                post.getCreatedBy().getFullName()
            );
            responses.add(response);
        }
        
        return responses;
    }

    public PostResponse getPostById(Long id) {
        Post post = postRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        
        return new PostResponse(
            "Post found",
            post.getTitle(),
            post.getContent(),
            post.getVisibility(),
            post.getCreatedAt(),
            post.getCreatedBy().getFullName()
        );
    }

    public List<PostResponse> getPostsByAuthorId(Long authorId) {
        if (!authorRepo.existsById(authorId)) {
            throw new RuntimeException("Author not found");
        }
        
        List<Post> posts = postRepo.findByCreatedById(authorId);
        List<PostResponse> responses = new ArrayList<>();
        
        for (Post post : posts) {
            PostResponse response = new PostResponse(
                "Post found",
                post.getTitle(),
                post.getContent(),
                post.getVisibility(),
                post.getCreatedAt(),
                post.getCreatedBy().getFullName()
            );
            responses.add(response);
        }
        
        return responses;
    }

    public PostResponse updatePost(Long id, String title, String content) {
        Post post = postRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        
        post.setTitle(title);
        post.setContent(content);
        
        Post updatedPost = postRepo.save(post);
        
        return new PostResponse(
            "Post updated successfully",
            updatedPost.getTitle(),
            updatedPost.getContent(),
            updatedPost.getVisibility(),
            updatedPost.getCreatedAt(),
            updatedPost.getCreatedBy().getFullName()
        );
    }

    public String deletePostById(Long id) {
        if (!postRepo.existsById(id)) {
            throw new RuntimeException("Post not found");
        }
        
        postRepo.deleteById(id);
        return "Post deleted successfully";
    }

    public String deletePostsByAuthorId(Long authorId) {
        if (!authorRepo.existsById(authorId)) {
            throw new RuntimeException("Author not found");
        }
        
        postRepo.deleteByCreatedById(authorId);
        return "All posts by author deleted successfully";
    }

    public String deletePostsByPeriod(LocalDateTime start, LocalDateTime end) {
        List<Post> posts = postRepo.findByCreatedAtBetween(start, end);
        postRepo.deleteAll(posts);
        return "Posts deleted successfully. Count: " + posts.size();
    }
}
