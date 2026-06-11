package rutasturisticas.api.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rutasturisticas.api.modelo.Ciudad;

@Repository
public interface ICiudadRepositorio extends JpaRepository<Ciudad, Integer>{

}

