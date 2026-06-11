package rutasturisticas.api.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rutasturisticas.api.modelo.Tipo;

@Repository
public interface ITipoRepositorio extends JpaRepository<Tipo, Integer>{

}
