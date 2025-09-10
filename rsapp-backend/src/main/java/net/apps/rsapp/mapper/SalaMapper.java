package net.apps.rsapp.mapper;

import net.apps.rsapp.dto.SalaDTO;
import net.apps.rsapp.entity.Sala;

public class SalaMapper {

    public static Sala mapToSala(SalaDTO salaDTO){
        Sala sala = new Sala();
        sala.setSiglaFac(salaDTO.getSiglaFac());
        sala.setSiglaCampi(salaDTO.getSiglaCampi());
        sala.setIdBloco(salaDTO.getIdBloco());
        sala.setNmrSala(salaDTO.getNmrSala());
        return sala;
    }

    public static SalaDTO mapToSalaDTO(Sala sala){
        return new SalaDTO(
            sala.getSiglaFac(),
            sala.getSiglaCampi(),
            sala.getIdBloco(),
            sala.getNmrSala()
        );
    }
}
