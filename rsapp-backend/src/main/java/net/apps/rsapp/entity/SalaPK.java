package net.apps.rsapp.entity;

import java.io.Serializable;
import java.util.Objects;

public class SalaPK implements Serializable {
    private String siglaCampi;
    private String idBloco;
    private int nmrSala;

    public SalaPK(){}

    public SalaPK(String siglaCampi, String idBloco, int nmrSala){
        this.siglaCampi = siglaCampi;
        this.idBloco = idBloco;
        this.nmrSala = nmrSala;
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
    public boolean equals(Object o){
        if (this == o)
            return true;
        if (!(o instanceof Sala))
            return false;
        
        SalaPK salaPK = (SalaPK) o;
        return  Objects.equals(this.siglaCampi, salaPK.siglaCampi) &&
                Objects.equals(this.idBloco, salaPK.idBloco) &&
                Objects.equals(this.nmrSala, salaPK.nmrSala);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.siglaCampi, this.idBloco, this.nmrSala);
    }
}
