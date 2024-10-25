package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.communities.Community;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CommunityRepository extends MongoRepository<Community,String> {

    List<Community> findByMembersContaining(User user);
    List<Community> findByPendingMembersContaining(User user);
    List<Community> findByIsPrivate(boolean isPrivate);
}

