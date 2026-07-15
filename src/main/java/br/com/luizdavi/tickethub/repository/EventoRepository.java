package br.com.luizdavi.tickethub.repository;

import br.com.luizdavi.tickethub.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento, Long> {

}
