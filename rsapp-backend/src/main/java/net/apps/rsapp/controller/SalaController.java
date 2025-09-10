package net.apps.rsapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.apps.rsapp.dto.SalaDTO;
import net.apps.rsapp.service.SalaService;

@RestController
@RequestMapping("/sala")
public class SalaController {

    private final SalaService salaService;
    public SalaController(SalaService salaService){
        this.salaService = salaService;
    }

    @GetMapping
    public ResponseEntity<List<SalaDTO>> all() {
        List<SalaDTO> salas = salaService.findAllSalas();
        return new ResponseEntity<>(salas, HttpStatus.OK); 
    }

    @PostMapping
    public ResponseEntity<SalaDTO> createSala(@RequestBody SalaDTO salaDTO){
        SalaDTO savedSala = salaService.createSala(salaDTO);
        return new ResponseEntity<>(savedSala, HttpStatus.CREATED);
    }

     @DeleteMapping("/{siglaCampi}/{idBloco}/{nmrSala}")
    public ResponseEntity<String> deleteSala(
        @PathVariable("siglaCampi") String siglaCampi,
        @PathVariable("idBloco") String idBloco,
        @PathVariable("nmrSala") int nmrSala)
    {
        salaService.deleteSala(siglaCampi, idBloco, nmrSala);
        return new ResponseEntity<>("Reserva deletada!", HttpStatus.OK);
    }
}
