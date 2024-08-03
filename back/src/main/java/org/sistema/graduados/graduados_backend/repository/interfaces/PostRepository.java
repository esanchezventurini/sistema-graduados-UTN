package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.sistema.graduados.graduados_backend.model.User;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends MongoRepository<Post,String> {
    List<Post> findByStatusAndCommunity_Id(Integer status, String communityId);
    List<Post> findByStatusAndAuthorAndCommunity_Id(Integer status, User author, String communityId);
    List<Post> findByCommunity_IdAndStatus(String communityId, Integer status);
}
