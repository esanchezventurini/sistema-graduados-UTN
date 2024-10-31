package org.sistema.graduados.graduados_backend.controller;

import lombok.extern.slf4j.Slf4j;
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

@Slf4j
@RestController
@RequestMapping(
        path = "/api/communities"
)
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
        log.info("Request to create a new community {}",community.getName());
        var createdCommunity = communityService.createCommunity(community);
        log.info("Community {} created successfully",createdCommunity.getName());
        return ResponseEntity.ok(createdCommunity);
    }

    @GetMapping()
    ResponseEntity<List<CommunityResponseDTO>> getAllCommunities() {
        log.info("Request to get all communities");
        var communities = communityService.getAllCommunities();
        log.info("Communities obtained successfully");
        return ResponseEntity.ok(communities);
    }

    @GetMapping("/public")
    ResponseEntity<List<CommunityResponseDTO>> getPublicCommunities() {
        log.info("Request to get public communities");
        var communities = communityService.getCommunitiesByPrivacy(false);
        log.info("Public communities obtained successfully");
        return ResponseEntity.ok(communities);
    }

    @GetMapping("/private")
    ResponseEntity<List<CommunityResponseDTO>> getPrivateCommunities() {
        log.info("Request to get private communities");
        var communities = communityService.getCommunitiesByPrivacy(true);
        log.info("Private communities obtained successfully");
        return ResponseEntity.ok(communities);
    }

    @GetMapping("/{communityId}/posts")
    ResponseEntity<List<PostResponseDTO>> getPostsByCommunity(@PathVariable String communityId) {
        log.info("Request to get posts by community {}",communityId);
        var posts = postService.getPostsByCommunityAndStatus(communityId, PostStatus.PUBLISHED);
        log.info("Posts obtained successfully for community {}",communityId);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/{communityId}/posts/pending")
    ResponseEntity<List<PostResponseDTO>> getPendingPostsByCommunity(@PathVariable String communityId) {
        log.info("Request to get pending posts by community {}",communityId);
        var posts = postService.getPostsByCommunityAndStatus(communityId, PostStatus.PENDING);
        log.info("Posts obtained pending successfully for community {}",communityId);
        return ResponseEntity.ok(posts);
    }

    @PatchMapping("/{communityId}/posts/{postId}/approve")
    void approveCommunityPost(@PathVariable String communityId, @PathVariable String postId) {
        log.info("Request to approve community post with id {}", postId);
        postService.approveCommunityPost(communityId, postId);
        log.info("Community post with id {} approved successfully", postId);
    }

    @PatchMapping("/{communityId}/posts/{postId}/reject")
    void rejectCommunityPost(@PathVariable String communityId, @PathVariable String postId) {
        log.info("Request to reject community post with id {}", postId);
        postService.rejectCommunityPost(communityId, postId, "Rejected by community admin");
        log.info("Community post with id {} rejected successfully", postId);
    }

    @PostMapping("/{communityId}/posts")
    ResponseEntity<PostResponseDTO> createCommunityPost(@RequestBody CreatePostDTO post, @PathVariable String communityId) {
        log.info("Request to create a new post in community {}",communityId);
        var createdPost = postService.createPost(post, communityId);
        log.info("Post created successfully for community {}",communityId);
        return ResponseEntity.ok(createdPost);
    }

    @PutMapping("/{communityId}")
    ResponseEntity<CommunityResponseDTO> editCommunity(@PathVariable String communityId, @RequestBody CommunityDTO community) {
        log.info("Request to edit community {}",communityId);
        var editedCommunity = communityService.editCommunity(communityId, community);
        log.info("Community {} edited successfully",communityId);
        return ResponseEntity.ok(editedCommunity);
    }

    @PostMapping("/{communityId}/members")
    ResponseEntity<CommunityResponseDTO> addMember(@PathVariable String communityId, @RequestBody UserIdDTO dto) {
        log.info("Request to add member {} to community {}",dto.getUserId(),communityId);
        var community = communityService.addMember(communityId, dto.getUserId());
        log.info("Member {} added successfully to community {}",dto.getUserId(),communityId);
        return ResponseEntity.ok(community);
    }

    @DeleteMapping("/{communityId}/members/{userId}")
    ResponseEntity<CommunityResponseDTO> removeMember(@PathVariable String communityId, @PathVariable String userId) {
        log.info("Request to remove member {} from community {}",userId,communityId);
        var community = communityService.removeMember(communityId, userId);
        log.info("Member {} removed successfully from community {}",userId,communityId);
        return ResponseEntity.ok(community);
    }

    @DeleteMapping("/{communityId}/pendingMembers/{userId}")
    ResponseEntity<CommunityResponseDTO> rejectMember(@PathVariable String communityId, @PathVariable String userId) {
        log.info("Request to reject member {} from community {}",userId,communityId);
        communityService.rejectMember(communityId, userId);
        log.info("Member {} rejected successfully from community {}",userId,communityId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{communityId}/pendingMembers")
    ResponseEntity<CommunityResponseDTO> requestMembership(@PathVariable String communityId) {
        log.info("Request to request membership to community {}",communityId);
        communityService.requestMembership(communityId);
        log.info("Membership requested successfully to community {}",communityId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{communityId}/pendingMembers")
    void cancelRequestMembership(@PathVariable String communityId) {
        log.info("Request to cancel request membership to community {}",communityId);
        communityService.cancelMembershipRequest(communityId);
        log.info("Membership request to community cancelled successfully {}",communityId);
    }

    @GetMapping("/communities/me")
    ResponseEntity<List<CommunityResponseDTO>> getMyCommunities() {
        log.info("Request to get my communities");
        var communities = communityService.getMyCommunities();
        log.info("My communities obtained successfully");
        return ResponseEntity.ok(communities);
    }

    @GetMapping("/users/{userId}")
    ResponseEntity<List<CommunityResponseDTO>> getCommunitiesByUserId(@PathVariable String userId) {
        log.info("Request to get communities for user with id " + userId);
        var communities = communityService.getCommunitiesByUser(userId);
        log.info("Communities for user with id " + userId + " obtained successfully");
        return ResponseEntity.ok(communities);
    }

    @GetMapping("/communities/pending/me")
    ResponseEntity<List<CommunityResponseDTO>> getMyPendingCommunities() {
        log.info("Request to get my pending communities");
        var communities = communityService.getMyPendingCommunities();
        log.info("My pending communities obtained successfully");
        return ResponseEntity.ok(communities);
    }

    @GetMapping("/{communityId}")
    ResponseEntity<CommunityResponseDTO> getCommunityById(@PathVariable String communityId) {
        log.info("Request to get community {}",communityId);
        var community = communityService.getCommunityDTOById(communityId);
        log.info("Community {} obtained successfully",communityId);
        return ResponseEntity.ok(community);
    }

    @PostMapping("/{communityId}/admins")
    ResponseEntity<CommunityResponseDTO> addAdmin(@PathVariable String communityId, @RequestBody UserIdDTO dto) {
        log.info("Request to add admin {} to community {}",dto.getUserId(),communityId);
        communityService.addAdmin(communityId, dto.getUserId());
        log.info("Admin {} added successfully to community {}",dto.getUserId(),communityId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{communityId}/admins/{userId}")
    ResponseEntity<CommunityResponseDTO> removeAdmin(@PathVariable String communityId, @PathVariable String userId) {
        log.info("Request to remove admin {} from community {}",userId,communityId);
        communityService.removeAdmin(communityId, userId);
        log.info("Admin {} removed successfully from community {}",userId,communityId);
        return ResponseEntity.ok().build();
    }
}
