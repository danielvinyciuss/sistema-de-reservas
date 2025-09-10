package net.apps.rsapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@IdClass( SalaPK.class )
@Table(name = "sala")
public class Sala {

    @Column(name = "siglafac", columnDefinition = "CHAR(3)", length = 3)
    private String siglaFac;

    @Id
    @Column(name = "siglacampi", columnDefinition = "CHAR(4)", length = 4)
    private String siglaCampi;
        
    @Id
    @Column(name = "idbloco", columnDefinition = "CHAR(4)", length = 4)
    private String idBloco;
    
    @Id
    @Column(name = "nmrsala", columnDefinition = "SMALLINT")
    private int nmrSala;

    public SalaPK getPK(){
        return new SalaPK(siglaCampi, idBloco, nmrSala);
    }

    public void setPK(SalaPK pk){
        this.siglaCampi = pk.getSiglaCampi();
        this.idBloco = pk.getIdBloco();
        this.nmrSala = pk.getNmrSala();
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

    @Override
    public String toString(){
        return "Sala{" + "siglacampi=" + this.siglaCampi + ", idbloco=" + 
            this.idBloco + "nmrsala=" + this.nmrSala +'}';
    }

}
