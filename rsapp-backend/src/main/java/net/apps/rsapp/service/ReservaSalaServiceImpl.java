package net.apps.rsapp.service;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import net.apps.rsapp.dto.ReservaSalaDTO;
import net.apps.rsapp.entity.ReservaSala;
import net.apps.rsapp.entity.ReservaSalaPK;
import net.apps.rsapp.mapper.ReservaSalaMapper;
import net.apps.rsapp.repository.ReservaSalaRepository;

@Service
public class ReservaSalaServiceImpl implements ReservaSalaService{
    
    private final ReservaSalaRepository reservaSalaRepository;

    public ReservaSalaServiceImpl(ReservaSalaRepository reservaSalaRepository, UsuarioService usuarioService){
        this.reservaSalaRepository = reservaSalaRepository;
    }

    @Override
    public ReservaSalaDTO createReservaSala(ReservaSalaDTO reservaSalaCreateDTO){
        ReservaSala reservaSala = ReservaSalaMapper.mapToReservaSala(reservaSalaCreateDTO);
        ReservaSala savedReservaSala = reservaSalaRepository.save(reservaSala);
        return ReservaSalaMapper.mapToReservaSalaDTO(savedReservaSala);
    }

    @Override
    public List<ReservaSalaDTO> readReservaSala() {
        List<ReservaSala> reservasSala = reservaSalaRepository.findAll();
        return reservasSala.stream().map((reservaSala) -> 
            ReservaSalaMapper.mapToReservaSalaDTO(reservaSala)).
            collect(Collectors.toList());
    }

    @Override
    public void deleteReservaSala(String emailUsuario, String siglacampi, String idbloco, int nmrsala){

        String emailDecodificado = URLDecoder.decode(emailUsuario, StandardCharsets.UTF_8);
        String siglaCampiDecoficado = URLDecoder.decode(siglacampi, StandardCharsets.UTF_8);
        String idBlocoDecodificado = URLDecoder.decode(idbloco, StandardCharsets.UTF_8);

        ReservaSalaPK reservaSalaPK = new ReservaSalaPK();
        reservaSalaPK.setEmailUsuario(emailDecodificado);
        reservaSalaPK.setSiglaCampi(siglaCampiDecoficado);
        reservaSalaPK.setIdBloco(idBlocoDecodificado);
        reservaSalaPK.setNmrSala(nmrsala);
        reservaSalaRepository.deleteById(reservaSalaPK);
    }
}
