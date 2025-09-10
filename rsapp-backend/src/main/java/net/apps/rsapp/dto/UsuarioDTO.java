package net.apps.rsapp.dto;

public class UsuarioDTO {
    private String email;
    private String siglaFac;

    public UsuarioDTO() {
    }

    public UsuarioDTO(String email, String siglaFac) {
        this.email = email;
        this.siglaFac = siglaFac;
    }

    public String getEmail() {
        return this.email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    public String getSiglaFac() {
        return this.siglaFac;
    }

    public void setSiglaFac(String siglafac) {
        this.siglaFac = siglafac;
    }
}
