package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.communities.CommunityDTO;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.communities.Community;

import java.util.List;

public interface CommunityService {
    Community createCommunity(CommunityDTO community);
    List<Community> getCommunities();
    Community getCommunityById(String communityId);
    void validateUserIsCommunityMember(Community community, User user);
    Community editCommunity(String communityId, CommunityDTO communityDTO);
    Community addMember(String communityId, String userId);
    Community removeMember(String communityId, String userId);
    void rejectMember(String communityId, String userId);
    void requestMembership(String communityId);
    List<Community> getMyCommunities();
    List<Community> getMyPendingCommunities();
}
