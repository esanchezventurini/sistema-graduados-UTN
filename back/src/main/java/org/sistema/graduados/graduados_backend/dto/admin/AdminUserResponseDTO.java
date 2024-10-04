package org.sistema.graduados.graduados_backend.dto.admin;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;

@Setter
@NoArgsConstructor
public class AdminUserResponseDTO {
    private ObjectId id;
    @Getter
    private String firstName;
    @Getter
    private String lastName;
    @Getter
    private String email;

    public String getId() {
        return this.id.toString();
    }


}
