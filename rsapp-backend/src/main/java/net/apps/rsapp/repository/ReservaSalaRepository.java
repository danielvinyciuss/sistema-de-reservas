package net.apps.rsapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.apps.rsapp.entity.ReservaSala;
import net.apps.rsapp.entity.ReservaSalaPK;

public interface ReservaSalaRepository extends JpaRepository<ReservaSala, ReservaSalaPK>{
    void deleteById(ReservaSalaPK reservaSalaPK);
}
