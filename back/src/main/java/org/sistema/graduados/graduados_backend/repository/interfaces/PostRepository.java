package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.sistema.graduados.graduados_backend.model.User;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends MongoRepository<Post,String> {
    List<Post> findByStatus(Integer status);
    List<Post> findByStatusAndAuthor(Integer status, User author);
}
