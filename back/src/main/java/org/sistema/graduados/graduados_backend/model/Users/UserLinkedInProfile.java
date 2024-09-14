package org.sistema.graduados.graduados_backend.model.Users;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserLinkedInProfile {
    private String UserId;
    private String Name;
    private String GivenName;
    private String FamilyName;
    private String Picture;
    private String Language;
    private String Country;
    private String Email;
    private boolean EmailVerified;
    private String UrlUserLinkedIn;

}