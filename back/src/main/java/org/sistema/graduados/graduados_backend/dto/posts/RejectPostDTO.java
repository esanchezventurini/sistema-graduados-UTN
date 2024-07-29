package org.sistema.graduados.graduados_backend.dto.posts;

public class RejectPostDTO {
    private String rejectionReason;

    public RejectPostDTO() {
    }

    public RejectPostDTO(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }
}
