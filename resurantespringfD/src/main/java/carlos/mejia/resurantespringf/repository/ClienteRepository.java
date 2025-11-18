package carlos.mejia.resurantespringf.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import carlos.mejia.resurantespringf.entity.Cliente;



public interface ClienteRepository  extends JpaRepository<Cliente, Integer> {
	
	List<Cliente> findByNombreclienteContainingIgnoreCase(String nombrecliente);
	
	
	Optional<Cliente> findByIdUsuario(Integer idUsuario);

}
