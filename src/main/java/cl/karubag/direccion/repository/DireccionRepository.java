package cl.karubag.direccion.repository;

import cl.karubag.direccion.model.Direccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DireccionRepository extends JpaRepository<Direccion, Long> {

    List<Direccion> findByClienteId(Long clienteId);

    List<Direccion> findByActivoTrue();

    List<Direccion> findByComuna(String comuna);
}
