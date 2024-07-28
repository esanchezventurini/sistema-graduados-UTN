package org.sistema.graduados.graduados_backend.dto.posts;

public class CreatePostDTO {
    private String title;

    private String content;

    private String image;

    public CreatePostDTO() {
    }

    public CreatePostDTO(String title, String content, String image) {
        this.title = title;
        this.content = content;
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
