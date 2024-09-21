package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Date;
import java.util.List;

public interface JobPostRepository extends MongoRepository<JobPost,String> {
    List<JobPost> findByActiveAndFinishDateIsBefore(boolean active, Date dateBefore);
}
