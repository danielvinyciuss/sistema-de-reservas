package net.apps.rsapp.service;
import java.util.List;

import net.apps.rsapp.dto.ReservaSalaDTO;

public interface ReservaSalaService {
    public ReservaSalaDTO createReservaSala(ReservaSalaDTO reservaSalaCreateDTO);

    public List<ReservaSalaDTO> readReservaSala();

    public void deleteReservaSala(String emailUsuario,String siglacampi, String idbloco, int nmrsala);

}
