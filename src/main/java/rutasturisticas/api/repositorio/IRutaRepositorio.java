package rutasturisticas.api.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rutasturisticas.api.modelo.Ruta;

@Repository
public interface IRutaRepositorio extends JpaRepository<Ruta, Integer>{

    public List<Ruta> findByCiudadId(int idCiudad);
}