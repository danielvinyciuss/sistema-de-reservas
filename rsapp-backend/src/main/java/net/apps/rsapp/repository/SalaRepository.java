package net.apps.rsapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import net.apps.rsapp.dto.SalaDTO;
import net.apps.rsapp.entity.Sala;
import net.apps.rsapp.entity.SalaPK;

import java.util.List;

public interface SalaRepository extends JpaRepository<Sala, SalaPK> {
    @Query("SELECT NEW net.apps.rsapp.dto.SalaDTO(s.siglaFac, s.siglaCampi, s.idBloco, s.nmrSala) FROM Sala s")
    List<SalaDTO> findAllSalas();

    public void deleteById(SalaPK salaPK);
}
