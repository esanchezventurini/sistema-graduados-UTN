package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.sistema.graduados.graduados_backend.model.Users.DocumentIdentifier;
import org.sistema.graduados.graduados_backend.model.Users.DocumentType;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User,String> {

    //TODO: cambiar por Optional«Usuer»
    User findByUserLinkedInId(String userLinkedinId);
    Optional<User> findByEmail(String email);
    Optional<User> findByDocumentTypeAndDocumentValue(DocumentType documentType,String documentValue);
    List<User> findAllByAdmin(boolean admin);
    List<User> findAllByPendingApprove(boolean pendingApprove);
    @NonNull
    Optional<User> findById(@NonNull String id);
    List<User> findAllByJobsAppliedContaining(JobPost jobPost);
}
