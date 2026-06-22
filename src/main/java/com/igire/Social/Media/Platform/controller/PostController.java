package com.igire.Social.Media.Platform.controller;

import com.igire.Social.Media.Platform.dtos.CreatePostRequest;
import com.igire.Social.Media.Platform.dtos.PostResponse;
import com.igire.Social.Media.Platform.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    private PostService postService;

    @PostMapping
    public PostResponse createPost(@RequestBody CreatePostRequest request) {
        return postService.createPost(request);
    }

    @GetMapping
    public List<PostResponse> getAllPosts() {
        return postService.getAllPosts();
    }

    @GetMapping("/{id}")
    public PostResponse getPostById(@PathVariable Long id) {
        return postService.getPostById(id);
    }

    @GetMapping("/author/{authorId}")
    public List<PostResponse> getPostsByAuthorId(@PathVariable Long authorId) {
        return postService.getPostsByAuthorId(authorId);
    }

    @PutMapping("/{id}")
    public PostResponse updatePost(@PathVariable Long id, @RequestParam String title, @RequestParam String content) {
        return postService.updatePost(id, title, content);
    }

    @DeleteMapping("/{id}")
    public String deletePostById(@PathVariable Long id) {
        return postService.deletePostById(id);
    }

    @DeleteMapping("/author/{authorId}")
    public String deletePostsByAuthorId(@PathVariable Long authorId) {
        return postService.deletePostsByAuthorId(authorId);
    }

    @DeleteMapping("/period")
    public String deletePostsByPeriod(@RequestParam String start, @RequestParam String end) {
        LocalDateTime startDate = LocalDateTime.parse(start);
        LocalDateTime endDate = LocalDateTime.parse(end);
        return postService.deletePostsByPeriod(startDate, endDate);
    }
}

