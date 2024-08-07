package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.dto.communities.CommunityDTO;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.communities.Community;
import org.sistema.graduados.graduados_backend.repository.interfaces.CommunityRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.CommunityService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommunityServiceImpl implements CommunityService {
    private final CommunityRepository communityRepository;
    private final UserService userService;

    public CommunityServiceImpl(CommunityRepository communityRepository, UserService userService) {
        this.communityRepository = communityRepository;
        this.userService = userService;
    }

    @Override
    public Community createCommunity(CommunityDTO communityDTO) {
        var currentUser = userService.getCurrentUser();

        var community = new Community(communityDTO.getName(),
                communityDTO.getDescription(),
                communityDTO.getImage(),
                currentUser,
                communityDTO.isPrivate());

        return communityRepository.save(community);
    }

    @Override
    public List<Community> getCommunities() {
        return communityRepository.findAll();
    }

    @Override
    public Community getCommunityById(String communityId) {
        return communityRepository.findById(communityId).orElseThrow();
    }

    @Override
    public Community editCommunity(String communityId, CommunityDTO communityDTO) {
        var community = getCommunityById(communityId);

        var currentUser = userService.getCurrentUser();

        validateUserIsCommunityAdmin(community, currentUser);

        community.setName(communityDTO.getName());
        community.setDescription(communityDTO.getDescription());
        community.setImage(communityDTO.getImage());
        community.setPrivate(communityDTO.isPrivate());

        return communityRepository.save(community);
    }

    @Override
    public Community addMember(String communityId, String userId) {
        var community = getCommunityById(communityId);

        if(community.isPrivate()) {
            validateUserIsCommunityAdmin(community, userService.getCurrentUser());

            removePendingMember(community, userId);
        }

        var user = userService.findById(userId);

        community.addMember(user);

        return communityRepository.save(community);
    }

    @Override
    public Community removeMember(String communityId, String userId) {
        var community = getCommunityById(communityId);

        validateUserIsCommunityAdmin(community, userService.getCurrentUser());

        var updatedMembers = community.getMembers().stream().filter(user -> !user.getId().toString().equals(userId)).toList();

        community.setMembers(updatedMembers);

        return communityRepository.save(community);
    }

    @Override
    public void rejectMember(String communityId, String userId) {
        var community = getCommunityById(communityId);

        validateUserIsCommunityAdmin(community, userService.getCurrentUser());

        removePendingMember(community, userId);

        communityRepository.save(community);
    }

    @Override
    public void requestMembership(String communityId) {
        var community = getCommunityById(communityId);

        var currentUser = userService.getCurrentUser();

        if(community.isMember(currentUser.getId())) {
            throw new AccessDeniedException("The user is already a member of the community");
        }

        community.addPendingMember(currentUser);

        communityRepository.save(community);
    }

    @Override
    public List<Community> getMyCommunities() {
        var currentUser = userService.getCurrentUser();

        return communityRepository.findByMembersContaining(currentUser);
    }

    @Override
    public List<Community> getMyPendingCommunities() {
        var currentUser = userService.getCurrentUser();

        return communityRepository.findByPendingMembersContaining(currentUser);
    }

    @Override
    public void validateUserIsCommunityMember(Community community, User user) {
        if(!community.isMember(user.getId())) {
            throw new AccessDeniedException("The user is not a member of the community");
        }
    }

    private void validateUserIsCommunityAdmin(Community community, User user) {
        if(!community.isAdmin(user.getId())) {
            throw new AccessDeniedException("The user is not an admin of the community");
        }
    }

    private void removePendingMember(Community community, String userId) {
        var updatedMembers = community.getPendingMembers().stream().filter(user -> !user.getId().toString().equals(userId)).toList();

        community.setPendingMembers(updatedMembers);
    }
}
