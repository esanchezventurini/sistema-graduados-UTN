package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.dto.UserIdDTO;
import org.sistema.graduados.graduados_backend.dto.communities.CommunityDTO;
import org.sistema.graduados.graduados_backend.dto.posts.CreatePostDTO;
import org.sistema.graduados.graduados_backend.model.communities.Community;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;
import org.sistema.graduados.graduados_backend.service.interfaces.CommunityService;
import org.sistema.graduados.graduados_backend.service.interfaces.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(
        path = "/api/communities"
)
@CrossOrigin(origins = "http://localhost:3000")
public class CommunityController {
    private final CommunityService communityService;
    private final PostService postService;

    @Autowired
    public CommunityController(CommunityService communityService, PostService postService) {
        this.communityService = communityService;
        this.postService = postService;
    }

    @PostMapping()
    ResponseEntity<Community> createCommunity(@RequestBody CommunityDTO community) {
        var createdCommunity = communityService.createCommunity(community);

        return ResponseEntity.ok(createdCommunity);
    }

    @GetMapping()
    ResponseEntity<List<Community>> getCommunities() {
        var communities = communityService.getCommunities();

        return ResponseEntity.ok(communities);
    }

    @GetMapping("/{communityId}/posts")
    ResponseEntity<List<Post>> getPostsByCommunity(@PathVariable String communityId) {
        var posts = postService.getPostsByCommunityAndStatus(communityId, PostStatus.PUBLISHED);

        return ResponseEntity.ok(posts);
    }

    @PostMapping("/{communityId}/posts")
    ResponseEntity<Post> createCommunityPost(@RequestBody CreatePostDTO post, @PathVariable String communityId) {
        var createdPost = postService.createPost(post, communityId);

        return ResponseEntity.ok(createdPost);
    }

    @PutMapping("/{communityId}")
    ResponseEntity<Community> editCommunity(@PathVariable String communityId, @RequestBody CommunityDTO community) {
        var editedCommunity = communityService.editCommunity(communityId, community);

        return ResponseEntity.ok(editedCommunity);
    }

    @PostMapping("/{communityId}/members")
    ResponseEntity<Community> addMember(@PathVariable String communityId, @RequestBody UserIdDTO dto) {
        var community = communityService.addMember(communityId, dto.getUserId());

        return ResponseEntity.ok(community);
    }

    @DeleteMapping("/{communityId}/members/{userId}")
    ResponseEntity<Community> removeMember(@PathVariable String communityId, @PathVariable String userId) {
        var community = communityService.removeMember(communityId, userId);

        return ResponseEntity.ok(community);
    }

    @DeleteMapping("/{communityId}/pendingMembers/{userId}")
    ResponseEntity<Community> rejectMember(@PathVariable String communityId, @PathVariable String userId) {
        communityService.rejectMember(communityId, userId);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/{communityId}/pendingMembers")
    ResponseEntity<Community> requestMembership(@PathVariable String communityId) {
        communityService.requestMembership(communityId);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/communities/me")
    ResponseEntity<List<Community>> getMyCommunities() {
        var communities = communityService.getMyCommunities();

        return ResponseEntity.ok(communities);
    }

    @GetMapping("/communities/pending/me")
    ResponseEntity<List<Community>> getMyPendingCommunities() {
        var communities = communityService.getMyPendingCommunities();

        return ResponseEntity.ok(communities);
    }
}
