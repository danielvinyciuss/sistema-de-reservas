package net.apps.rsapp.service;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.stereotype.Service;

import net.apps.rsapp.dto.SalaDTO;
import net.apps.rsapp.entity.Sala;
import net.apps.rsapp.entity.SalaPK;
import net.apps.rsapp.mapper.SalaMapper;
import net.apps.rsapp.repository.SalaRepository;

@Service
public class SalaServiceImpl implements SalaService{
    private final SalaRepository salaRepository;

    public SalaServiceImpl(SalaRepository salaRepository){
        this.salaRepository = salaRepository;
    }

    @Override
    public List<SalaDTO> findAllSalas() {
        return salaRepository.findAllSalas();
    }

    @Override
    public SalaDTO createSala(SalaDTO salaDTO){
        Sala newSala = SalaMapper.mapToSala(salaDTO);
        Sala savedSala = salaRepository.save(newSala);
        return SalaMapper.mapToSalaDTO(savedSala);
    }

    @Override
    public void deleteSala(String siglaCampi, String idBloco, int nmrSala){

        String siglaCampiDecoficado = URLDecoder.decode(siglaCampi, StandardCharsets.UTF_8);
        String idBlocoDecodificado = URLDecoder.decode(idBloco, StandardCharsets.UTF_8);

        SalaPK salaPK = new SalaPK();
        salaPK.setSiglaCampi(siglaCampiDecoficado);
        salaPK.setIdBloco(idBlocoDecodificado);
        salaPK.setNmrSala(nmrSala);
        salaRepository.deleteById(salaPK);
    }
    
}
