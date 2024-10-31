package org.sistema.graduados.graduados_backend.service;

import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.communities.CommunityDTO;
import org.sistema.graduados.graduados_backend.dto.communities.CommunityResponseDTO;
import org.sistema.graduados.graduados_backend.exception.Community.*;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.communities.Community;
import org.sistema.graduados.graduados_backend.repository.interfaces.CommunityRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.CommunityService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class CommunityServiceImpl implements CommunityService {
    private final CommunityRepository communityRepository;
    private final UserService userService;
    private final ModelMapper mapper;


    public CommunityServiceImpl(CommunityRepository communityRepository, UserService userService) {
        this.communityRepository = communityRepository;
        this.userService = userService;
        this.mapper= new ModelMapper();
    }

    @Override
    public CommunityResponseDTO createCommunity(CommunityDTO communityDTO) {
        var currentUser = userService.getCurrentUser();

        var community = new Community(communityDTO.getName(),
                communityDTO.getDescription(),
                communityDTO.getImage(),
                currentUser,
                communityDTO.getIsPrivate());

        var communityResponse=communityRepository.save(community);
        return mapper.map(communityResponse, CommunityResponseDTO.class);
    }

    @Override
    public List<CommunityResponseDTO> getAllCommunities() {
        List<Community> communities=communityRepository.findAll();
        if( !communities.isEmpty()){
            return communities.stream().map(community -> mapper.map(community, CommunityResponseDTO.class)).toList();
        }
        return new ArrayList<>();
    }

    @Override
    public List<CommunityResponseDTO> getCommunitiesByPrivacy(boolean isPrivate) {
        List<Community> communities = communityRepository.findByIsPrivate(isPrivate);
        if( !communities.isEmpty()){
            return communities.stream().map(community -> mapper.map(community, CommunityResponseDTO.class)).toList();
        }
        return new ArrayList<>();
    }

    @Override
    public Community getCommunityById(String communityId) {
        return communityRepository.findById(communityId).orElseThrow(()->
                new CommunityNotFoundException("Community with id "+ communityId +" not found")
        );
    }

    @Override
    public CommunityResponseDTO getCommunityDTOById(String communityId) {
        var community = getCommunityById(communityId);
        return mapper.map(community, CommunityResponseDTO.class);
    }

    @Override
    public CommunityResponseDTO editCommunity(String communityId, CommunityDTO communityDTO) {
        var community = getCommunityById(communityId);

        var currentUser = userService.getCurrentUser();

        validateUserIsCommunityAdmin(community, currentUser);

        community.setName(communityDTO.getName());
        community.setDescription(communityDTO.getDescription());
        community.setImage(communityDTO.getImage());
        community.setIsPrivate(communityDTO.getIsPrivate());

        var communityResponse=communityRepository.save(community);
        return mapper.map(communityResponse, CommunityResponseDTO.class);
    }

    @Override
    public CommunityResponseDTO addMember(String communityId, String userId) {
        var community = getCommunityById(communityId);

        validateUserIsCommunityAdmin(community, userService.getCurrentUser());

        var user = userService.findById(userId);

        community.addMember(user);
        removePendingMember(community, userId);

        var communityResponse= communityRepository.save(community);

        return mapper.map(communityResponse, CommunityResponseDTO.class);
    }

    @Override
    public CommunityResponseDTO removeMember(String communityId, String userId) {
        var community = getCommunityById(communityId);

        validateUserIsCommunityAdmin(community, userService.getCurrentUser());

        var updatedMembers = community.getMembers().stream().filter(user -> !user.getId().toString().equals(userId)).toList();

        community.setMembers(updatedMembers);

        var communityResponse= communityRepository.save(community);
        return mapper.map(communityResponse, CommunityResponseDTO.class);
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
            throw new UserAlreadyCommunityMemberException("The user is already a member of the community");
        }

        if(community.getIsPrivate())
            community.addPendingMember(currentUser);
        else
            community.addMember(currentUser);

        communityRepository.save(community);
    }

    @Override
    public void cancelMembershipRequest(String communityId) {
        var community = getCommunityById(communityId);

        var currentUser = userService.getCurrentUser();

        removePendingMember(community, currentUser.getId().toString());

        communityRepository.save(community);
    }

    @Override
    public List<CommunityResponseDTO> getMyCommunities() {
        var currentUser = userService.getCurrentUser();

        List<Community> communities=communityRepository.findByMembersContaining(currentUser);
        if( !communities.isEmpty()){
            return communities.stream().map(community -> mapper.map(community, CommunityResponseDTO.class)).toList();
        }
        return new ArrayList<>();
    }

    @Override
    public List<CommunityResponseDTO> getMyPendingCommunities() {
        var currentUser = userService.getCurrentUser();

        List<Community> communities=communityRepository
                .findByPendingMembersContaining(currentUser);
        if( !communities.isEmpty()){
            return communities.stream().map(community -> mapper.map(community, CommunityResponseDTO.class)).toList();
        }
        return new ArrayList<>();
    }

    @Override
    public void addAdmin(String communityId, String userId) {
        var community = getCommunityById(communityId);

        this.validateUserIsCommunityFounder(community);

        var user = userService.findById(userId);

        this.validateUserIsCommunityMember(community, user);

        community.addAdmin(user);

        communityRepository.save(community);
    }

    @Override
    public void removeAdmin(String communityId, String userId) {
        var community = getCommunityById(communityId);

        this.validateUserIsCommunityFounder(community);

        var updatedAdmins = community
                .getAdministrators()
                .stream()
                .filter(user -> !user.getId().toString().equals(userId))
                .toList();

        community.setAdministrators(updatedAdmins);

        communityRepository.save(community);
    }

    @Override
    public List<CommunityResponseDTO> getCommunitiesByUser(String userId) {
        var user = userService.findById(userId);

        List<Community> communities=communityRepository.findByMembersContaining(user);
        if( !communities.isEmpty()){
            return communities.stream().map(community -> mapper.map(community, CommunityResponseDTO.class)).toList();
        }
        return new ArrayList<>();
    }

    @Override
    public void validateUserIsCommunityMember(Community community, User user) {
        if(!community.isMember(user.getId())) {
            throw new NotACommunityMemberException("The user is not a member of the community");
        }
    }

    @Override
    public void validateUserIsCommunityAdmin(Community community, User user) {
        if(!community.isAdmin(user.getId())) {
            throw new NotACommunityAdminException("The user is not an admin of the community");
        }
    }

    private void validateUserIsCommunityFounder(Community community) {
        var currentUser = userService.getCurrentUser();

        if(!community.isFounder(currentUser.getId())) {
            throw new NotTheCommunityFounderException("The user is not the founder of the community");
        }
    }

    private void removePendingMember(Community community, String userId) {
        var updatedMembers = community.getPendingMembers().stream().filter(user -> !user.getId().toString().equals(userId)).toList();

        community.setPendingMembers(updatedMembers);
    }
}
