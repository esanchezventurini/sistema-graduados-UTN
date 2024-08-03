package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.dto.communities.CommunityDTO;
import org.sistema.graduados.graduados_backend.model.User;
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
    public void validateUserIsCommunityMember(Community community, User user) {
        if(!community.isMember(user.getId())) {
            throw new AccessDeniedException("The user is not a member of the community");
        }
    }

    @Override
    public Community editCommunity(String communityId, CommunityDTO communityDTO) {
        return null;
    }

    @Override
    public Community addMember(String communityId, String userId) {
        return null;
    }

    @Override
    public Community removeMember(String communityId, String userId) {
        return null;
    }

    @Override
    public void rejectMember(String communityId, String userId) {

    }

    @Override
    public void requestMembership(String communityId) {

    }
}
