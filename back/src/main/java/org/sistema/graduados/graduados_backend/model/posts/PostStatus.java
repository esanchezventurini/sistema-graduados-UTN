package org.sistema.graduados.graduados_backend.model.posts;

import lombok.Getter;

@Getter
public enum PostStatus {
    PENDING(0),
    PUBLISHED(1),
    REJECTED(2);

    private final int value;

    PostStatus(int value) {
        this.value = value;
    }

}
