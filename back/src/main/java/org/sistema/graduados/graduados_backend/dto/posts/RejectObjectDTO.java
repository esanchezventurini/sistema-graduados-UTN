package org.sistema.graduados.graduados_backend.dto.posts;

public class RejectObjectDTO {
    private String rejectionReason;

    public RejectObjectDTO() {
    }

    public RejectObjectDTO(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }
}
