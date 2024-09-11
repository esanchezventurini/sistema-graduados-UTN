package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.dto.UserIdDTO;
import org.sistema.graduados.graduados_backend.dto.communities.CommunityDTO;
import org.sistema.graduados.graduados_backend.dto.communities.CommunityResponseDTO;
import org.sistema.graduados.graduados_backend.dto.posts.CreatePostDTO;
import org.sistema.graduados.graduados_backend.dto.posts.responses.PostResponseDTO;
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
    ResponseEntity<CommunityResponseDTO> createCommunity(@RequestBody CommunityDTO community) {
        var createdCommunity = communityService.createCommunity(community);

        return ResponseEntity.ok(createdCommunity);
    }

    @GetMapping()
    ResponseEntity<List<CommunityResponseDTO>> getAllCommunities() {
        var communities = communityService.getAllCommunities();

        return ResponseEntity.ok(communities);
    }

    @GetMapping("/public")
    ResponseEntity<List<CommunityResponseDTO>> getPublicCommunities() {
        var communities = communityService.getPublicCommunities();

        return ResponseEntity.ok(communities);
    }

    @GetMapping("/{communityId}/posts")
    ResponseEntity<List<PostResponseDTO>> getPostsByCommunity(@PathVariable String communityId) {
        var posts = postService.getPostsByCommunityAndStatus(communityId, PostStatus.PUBLISHED);

        return ResponseEntity.ok(posts);
    }

    @PostMapping("/{communityId}/posts")
    ResponseEntity<PostResponseDTO> createCommunityPost(@RequestBody CreatePostDTO post, @PathVariable String communityId) {
        var createdPost = postService.createPost(post, communityId);

        return ResponseEntity.ok(createdPost);
    }

    @PutMapping("/{communityId}")
    ResponseEntity<CommunityResponseDTO> editCommunity(@PathVariable String communityId, @RequestBody CommunityDTO community) {
        var editedCommunity = communityService.editCommunity(communityId, community);

        return ResponseEntity.ok(editedCommunity);
    }

    @PostMapping("/{communityId}/members")
    ResponseEntity<CommunityResponseDTO> addMember(@PathVariable String communityId, @RequestBody UserIdDTO dto) {
        var community = communityService.addMember(communityId, dto.getUserId());

        return ResponseEntity.ok(community);
    }

    @DeleteMapping("/{communityId}/members/{userId}")
    ResponseEntity<CommunityResponseDTO> removeMember(@PathVariable String communityId, @PathVariable String userId) {
        var community = communityService.removeMember(communityId, userId);

        return ResponseEntity.ok(community);
    }

    @DeleteMapping("/{communityId}/pendingMembers/{userId}")
    ResponseEntity<CommunityResponseDTO> rejectMember(@PathVariable String communityId, @PathVariable String userId) {
        communityService.rejectMember(communityId, userId);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/{communityId}/pendingMembers")
    ResponseEntity<CommunityResponseDTO> requestMembership(@PathVariable String communityId) {
        communityService.requestMembership(communityId);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/communities/me")
    ResponseEntity<List<CommunityResponseDTO>> getMyCommunities() {
        var communities = communityService.getMyCommunities();

        return ResponseEntity.ok(communities);
    }

    @GetMapping("/communities/pending/me")
    ResponseEntity<List<CommunityResponseDTO>> getMyPendingCommunities() {
        var communities = communityService.getMyPendingCommunities();

        return ResponseEntity.ok(communities);
    }

    @GetMapping("/{communityId}")
    ResponseEntity<CommunityResponseDTO> getCommunityById(@PathVariable String communityId) {
        var community = communityService.getCommunityDTOById(communityId);

        return ResponseEntity.ok(community);
    }

    @PostMapping("/{communityId}/admins")
    ResponseEntity<CommunityResponseDTO> addAdmin(@PathVariable String communityId, @RequestBody UserIdDTO dto) {
        communityService.addAdmin(communityId, dto.getUserId());

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{communityId}/admins/{userId}")
    ResponseEntity<CommunityResponseDTO> removeAdmin(@PathVariable String communityId, @PathVariable String userId) {
        communityService.removeAdmin(communityId, userId);

        return ResponseEntity.ok().build();
    }
}
