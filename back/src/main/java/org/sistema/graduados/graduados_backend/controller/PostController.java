package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;
import org.sistema.graduados.graduados_backend.service.interfaces.PostService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(
        path = "/api/posts"
)
@CrossOrigin(origins = "http://localhost:3000")
public class PostController {
    private final PostService postService;

    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/pending")
    ResponseEntity<List<Post>> getPendingPosts() {
        var pendingPosts = postService.getPostsByStatus(PostStatus.PENDING);

        return ResponseEntity.ok(pendingPosts);
    }

    @GetMapping("/published")
    ResponseEntity<List<Post>> getPublishedPosts() {
        var pendingPosts = postService.getPostsByStatus(PostStatus.PUBLISHED);

        return ResponseEntity.ok(pendingPosts);
    }
}
