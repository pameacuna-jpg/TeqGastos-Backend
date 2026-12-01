package cl.teqmed.msgastos.repository;

import cl.teqmed.msgastos.entity.Gasto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GastoRepository extends JpaRepository<Gasto, Long> {

    List<Gasto> findByRendicionId(Long rendicionId);

    List<Gasto> findByCategoria(String categoria);

    List<Gasto> findByCentroCosto(String centroCosto);

    List<Gasto> findByMedioPago(String medioPago);
}