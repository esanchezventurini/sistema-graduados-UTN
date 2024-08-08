package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.sistema.graduados.graduados_backend.model.Events.Event;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PostRepository extends MongoRepository<Post,String> {
    List<Post> findByStatusAndCommunity_IdAndCreatedByAdmin(Integer status, String communityId, boolean createdByAdmin);
    List<Post> findByStatusAndAuthorAndCommunity_Id(Integer status, User author, String communityId);
    List<Post> findByCommunity_IdAndStatus(String communityId, Integer status);
    List<Post> findByCreatedByAdminAndEventIsFalse(boolean createdByAdmin);
    List<Post> findByCreatedByAdminAndCommunity_Id(boolean createdByAdmin, String communityId);
    List<Post> findByEvent(boolean isEvent);

}
