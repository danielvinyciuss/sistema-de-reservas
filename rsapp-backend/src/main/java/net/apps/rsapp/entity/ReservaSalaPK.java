package net.apps.rsapp.entity;

import java.util.Objects;

public class ReservaSalaPK {

    private String emailUsuario;
    private String siglaCampi;
    private String idBloco;
    private int nmrSala;

    public ReservaSalaPK() {
    }

    public ReservaSalaPK(String emailUsuario,
            String siglacampi,
            String idbloco,
            int nmrsala) {
        this.emailUsuario = emailUsuario;
        this.siglaCampi = siglacampi;
        this.idBloco = idbloco;
        this.nmrSala = nmrsala;
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof ReservaSala))
            return false;

        ReservaSalaPK reservaSalaPK = (ReservaSalaPK) o;
        return Objects.equals(this.emailUsuario, reservaSalaPK.emailUsuario) &&
                Objects.equals(this.siglaCampi, reservaSalaPK.siglaCampi) &&
                Objects.equals(this.idBloco, reservaSalaPK.idBloco) &&
                Objects.equals(this.nmrSala, reservaSalaPK.nmrSala);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.emailUsuario, this.idBloco, this.siglaCampi, this.nmrSala);
    }
}
