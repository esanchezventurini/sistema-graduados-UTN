package org.sistema.graduados.graduados_backend.dto.verifyAccountExistence;

public class VerifyAccountExistenceResponse {
    private Boolean emailAvailable;
    private Boolean dniAvailable;


    public VerifyAccountExistenceResponse(Boolean emailAvailable, Boolean dniAvailable) {
        this.emailAvailable = emailAvailable;
        this.dniAvailable = dniAvailable;
    }


    public Boolean getEmailAvailable() {
        return emailAvailable;
    }

    public void setEmailAvailable(Boolean emailAvailable) {
        this.emailAvailable = emailAvailable;
    }

    public Boolean getDniAvailable() {
        return dniAvailable;
    }

    public void setDniAvailable(Boolean dniAvailable) {
        this.dniAvailable = dniAvailable;
    }
}