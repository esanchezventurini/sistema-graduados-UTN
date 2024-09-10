package org.sistema.graduados.graduados_backend.dto.communities;

public class CommunityDTO {
    private String name;
    private String description;
    private String image;
    private boolean isPrivate;

    public CommunityDTO() {
    }

    public CommunityDTO(String name, String description, String image, boolean isPrivate) {
        this.name = name;
        this.description = description;
        this.image = image;
        this.isPrivate = isPrivate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public boolean getIsPrivate() {
        return isPrivate;
    }

    public void setIsPrivate(boolean isPrivate) {
        this.isPrivate = isPrivate;
    }
}
