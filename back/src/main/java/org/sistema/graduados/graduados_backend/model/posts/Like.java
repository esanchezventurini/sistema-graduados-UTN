package org.sistema.graduados.graduados_backend.model.posts;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.springframework.data.mongodb.core.mapping.DBRef;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Like {
    @DBRef
    private User user;
}
