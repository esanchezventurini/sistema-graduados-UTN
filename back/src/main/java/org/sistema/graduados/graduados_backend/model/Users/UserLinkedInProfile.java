package org.sistema.graduados.graduados_backend.model.Users;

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

    public String getUserId() {
        return UserId;
    }

    public void setUserId(String userId) {
        UserId = userId;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getGivenName() {
        return GivenName;
    }

    public void setGivenName(String givenName) {
        GivenName = givenName;
    }

    public String getFamilyName() {
        return FamilyName;
    }

    public void setFamilyName(String familyName) {
        FamilyName = familyName;
    }

    public String getPicture() {
        return Picture;
    }

    public void setPicture(String picture) {
        Picture = picture;
    }

    public String getLanguage() {
        return Language;
    }

    public void setLanguage(String language) {
        Language = language;
    }

    public String getCountry() {
        return Country;
    }

    public void setCountry(String country) {
        Country = country;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public boolean isEmailVerified() {
        return EmailVerified;
    }

    public void setEmailVerified(boolean emailVerified) {
        EmailVerified = emailVerified;
    }

    public String getUrlUserLinkedIn() {
        return UrlUserLinkedIn;
    }

    public void setUrlUserLinkedIn(String urlUserLinkedIn) {
        UrlUserLinkedIn = urlUserLinkedIn;
    }
}