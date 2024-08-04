package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.User;
import org.sistema.graduados.graduados_backend.model.communities.Community;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CommunityRepository extends MongoRepository<Community,String> {

    List<Community> findByMembersContaining(User user);
    List<Community> findByPendingMembersContaining(User user);
}

