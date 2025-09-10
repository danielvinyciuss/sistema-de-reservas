package net.apps.rsapp.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

@Entity
@IdClass(ReservaSalaPK.class)
@Table(name = "reservasala")
public class ReservaSala {

    @Id
    @Column(name = "emailusuario")
    private String emailUsuario;

    @Id
    @Column(name = "siglacampi", columnDefinition = "CHAR(4)", length = 4)
    private String siglaCampi;

    @Id
    @Column(name = "idbloco", columnDefinition = "CHAR(4)", length = 4)
    private String idBloco;

    @Id
    @Column(name = "nmrsala", columnDefinition = "SMALLINT")
    private int nmrSala;

    private LocalDateTime data_inicio;
    private LocalDateTime data_fim;

    public ReservaSalaPK getPK() {
        return new ReservaSalaPK(emailUsuario, siglaCampi, idBloco, nmrSala);
    }

    public void setPK(ReservaSalaPK pk) {
        this.emailUsuario = pk.getEmailUsuario();
        this.siglaCampi = pk.getSiglaCampi();
        this.idBloco = pk.getIdBloco();
        this.nmrSala = pk.getNmrSala();
    }

    // getters and setters
    public String getEmailUsuario() {
        return emailUsuario;
    }

    public void setEmailUsuario(String emailUsuario) {
        this.emailUsuario = emailUsuario;
    }

    public String getSiglaCampi() {
        return this.siglaCampi;
    }

    public void setSiglaCampi(String siglacampi) {
        this.siglaCampi = siglacampi;
    }

    public String getIdBloco() {
        return this.idBloco;
    }

    public void setIdBloco(String idbloco) {
        this.idBloco = idbloco;
    }

    public int getNmrSala() {
        return this.nmrSala;
    }

    public void setNmrSala(int nmrsala) {
        this.nmrSala = nmrsala;
    }

    public LocalDateTime getDataInicio() {
        return data_inicio;
    }

    public void setDataInicio(LocalDateTime data_inicio) {
        this.data_inicio = data_inicio;
    }

    public LocalDateTime getDataFim() {
        return data_fim;
    }

    public void setDataFim(LocalDateTime data_fim) {
        this.data_fim = data_fim;
    }

}