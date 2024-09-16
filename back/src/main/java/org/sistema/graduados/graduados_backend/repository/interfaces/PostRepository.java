package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends MongoRepository<Post,String> {
    List<Post> findByStatusAndBenefitAndCommunity_IdAndCreatedByAdminOrderByDateCreatedDesc(Integer status,Boolean isBenefit, String communityId, boolean createdByAdmin);
    List<Post> findByStatusAndAuthorAndBenefitAndCommunity_IdOrderByDateCreatedDescAndCommunity_IdOrderByDateCreatedDesc(Integer status, User author,Boolean isBenefit, String communityId);
    List<Post> findByCommunity_IdAndBenefitAndStatusOrderByDateCreatedDesc(String communityId,Boolean isBenefit, Integer status);
    List<Post> findByCreatedByAdminAndEventAndBenefit(boolean createdByAdmin, boolean isEvent,boolean isBenefit);
    List<Post> findByCreatedByAdminAndCommunity_Id(boolean createdByAdmin, String communityId);
    List<Post> findByEvent(boolean isEvent);
    List<Post> findByBenefit(boolean isBenefit);

}
