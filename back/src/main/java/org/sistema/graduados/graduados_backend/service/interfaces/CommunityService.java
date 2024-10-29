package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.communities.CommunityDTO;
import org.sistema.graduados.graduados_backend.dto.communities.CommunityResponseDTO;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.communities.Community;

import java.util.List;

public interface CommunityService {
    CommunityResponseDTO createCommunity(CommunityDTO community);
    List<CommunityResponseDTO> getAllCommunities();
    List<CommunityResponseDTO> getCommunitiesByPrivacy(boolean isPrivate);
    Community getCommunityById(String communityId);
    CommunityResponseDTO getCommunityDTOById(String communityId);
    void validateUserIsCommunityMember(Community community, User user);
    void validateUserIsCommunityAdmin(Community community, User user);
    CommunityResponseDTO editCommunity(String communityId, CommunityDTO communityDTO);
    CommunityResponseDTO addMember(String communityId, String userId);
    CommunityResponseDTO removeMember(String communityId, String userId);
    void rejectMember(String communityId, String userId);
    void requestMembership(String communityId);
    void cancelMembershipRequest(String communityId);
    List<CommunityResponseDTO> getMyCommunities();
    List<CommunityResponseDTO> getMyPendingCommunities();
    void addAdmin(String communityId, String userId);
    void removeAdmin(String communityId, String userId);
    List<CommunityResponseDTO> getCommunitiesByUser(String userId);
}
