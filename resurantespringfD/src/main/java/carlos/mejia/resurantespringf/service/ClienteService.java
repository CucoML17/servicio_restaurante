package carlos.mejia.resurantespringf.service;

import java.util.List;

import carlos.mejia.resurantespringf.dto.ClienteDto;
import carlos.mejia.resurantespringf.dto.ClienteRegistroRequest;

public interface ClienteService {
	
	//Registro
	ClienteDto createCliente (ClienteDto clienteDto);
	
	
	
	//Buscar por id un cliente
	ClienteDto getClienteById(Integer idCliente);
	
	//Buscar todos
	List<ClienteDto> getAllCliente();
	
	//Editar/actualizar datos
	ClienteDto updateCliente(Integer idCliente, ClienteDto updateCliente);
	
	//Eliminar - delente
	void deleteCliente(Integer idCliente);
	
	
	//Busquedas estandarizadas-------
	List<ClienteDto> buscaClientesByNombre(String nombreBusca);
	
	
	
	
	
	ClienteDto registerClienteWithUser(ClienteRegistroRequest request);
	
	
	ClienteDto getClienteByUserId(Integer idUsuario);
	
}
