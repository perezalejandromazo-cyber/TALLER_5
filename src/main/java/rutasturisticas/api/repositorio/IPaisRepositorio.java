package rutasturisticas.api.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import rutasturisticas.api.modelo.Pais;


@Repository
public interface IPaisRepositorio extends JpaRepository<Pais, Integer>{

}
