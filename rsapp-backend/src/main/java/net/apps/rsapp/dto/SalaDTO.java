package net.apps.rsapp.dto;

public class SalaDTO {
    private String siglaFac;
    private String siglaCampi;
    private String idBloco;
    private int nmrSala;;

    public SalaDTO() {}

    public SalaDTO(String siglaFac, String siglaCampi, String idBloco, int nmrSala) {
        this.siglaFac = siglaFac;
        this.siglaCampi = siglaCampi;
        this.idBloco = idBloco;
        this.nmrSala = nmrSala;
    }

    public String getSiglaFac(){
        return this.siglaFac;
    }

    public void setSiglaFac(String siglaFac){
        this.siglaFac = siglaFac;
    }

    public String getSiglaCampi(){
        return this.siglaCampi;
    }

    public void setSiglaCampi(String siglaCampi){
        this.siglaCampi = siglaCampi;
    }
    
    public String getIdBloco(){
        return this.idBloco;
    }

    public void setIdBloco(String idBloco){
        this.idBloco = idBloco;
    }

    public int getNmrSala(){
        return this.nmrSala;
    }

    public void setNmrSala(int nmrSala){
        this.nmrSala = nmrSala;
    }
}

