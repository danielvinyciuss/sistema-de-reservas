package net.apps.rsapp.service;

import java.util.List;

import net.apps.rsapp.dto.SalaDTO;

public interface SalaService {
    public List<SalaDTO> findAllSalas();
    public SalaDTO createSala(SalaDTO salaDTO);
    public void deleteSala(String siglaCampi, String idBloco, int nmrSala);
}
