package rutasturisticas.api.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rutasturisticas.api.modelo.Parada;

@Repository
public interface IParadaRepositorio extends JpaRepository<Parada, Integer>{

    List<Parada> findByRutaIdOrderByOrdenAsc(int idRuta);

}
