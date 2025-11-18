package carlos.mejia.resurantespringf.mapper;

import carlos.mejia.resurantespringf.dto.ClienteDto;
import carlos.mejia.resurantespringf.entity.Cliente;

public class ClienteMapper {
	
	//Esto es para Entidad a DTO
	public static ClienteDto mapToClienteDto(Cliente cliente) {
		
		return new ClienteDto(
					cliente.getIdcliente(),
					cliente.getNombrecliente(),
					cliente.getTelefono(),
					cliente.getCorreo(),
					cliente.getIdUsuario()
				);
	}
	
	//DTO a Entidad
	public static Cliente mapToCliente(ClienteDto clienteDto) {
		
		return new Cliente(
				clienteDto.getIdcliente(),
				clienteDto.getNombrecliente(),
				clienteDto.getTelefono(),
				clienteDto.getCorreo(),
				clienteDto.getIdUsuario()
			);
	}

	
}
