package carlos.mejia.resurantespringf.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import carlos.mejia.resurantespringf.dto.ClienteDto;
import carlos.mejia.resurantespringf.dto.ClienteRegistroRequest;
import carlos.mejia.resurantespringf.dto.RegistroRequestDto;
import carlos.mejia.resurantespringf.dto.UsuarioResponseDto;
import carlos.mejia.resurantespringf.entity.Cliente;
import carlos.mejia.resurantespringf.feing.AuthClientFeign;
import carlos.mejia.resurantespringf.mapper.ClienteMapper;
import carlos.mejia.resurantespringf.repository.ClienteRepository;
import carlos.mejia.resurantespringf.service.ClienteService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ClienteServiceImpl implements ClienteService{
	
	private ClienteRepository clienteRepository;
	
	private final AuthClientFeign authClient;
	
	@Override
	public ClienteDto createCliente (ClienteDto clienteDto) {
		
		//Obtiene DTO, asigna al cliente
		Cliente cliente = ClienteMapper.mapToCliente(clienteDto);
		//Guarda a nivel de base de datos el Cliente
		Cliente savedCliente = clienteRepository.save(cliente);
		
		
		//Retorna el cliente en forma de DTO que se acaba de guardar en la base de datos
		//Supongo yo para comprobar, ay no sé
		return ClienteMapper.mapToClienteDto(savedCliente);
		
		
	}
	
	@Override
	public ClienteDto getClienteById(Integer idCliente) {
		
		Cliente cliente = clienteRepository.findById(idCliente).orElse(null);

		return ClienteMapper.mapToClienteDto(cliente);		
	}

	@Override
	public List<ClienteDto> getAllCliente() {
		
		List<Cliente>  clientes = clienteRepository.findAll();		
		
		return clientes.stream().map((cliente) -> ClienteMapper.mapToClienteDto(cliente)) 
				.collect(Collectors.toList());
	}

	@Override
	public ClienteDto updateCliente(Integer idCliente, ClienteDto updateCliente) {
		
		Cliente cliente = clienteRepository.findById(idCliente).orElse(null);
		
		//Modificar los atributos
		cliente.setNombrecliente(updateCliente.getNombrecliente());
		cliente.setTelefono(updateCliente.getTelefono());
		cliente.setCorreo(updateCliente.getCorreo());
		
		
		
		//Guarda a nivel de base de datos el Cliente
		Cliente updatedCliente = clienteRepository.save(cliente);
		
		
		//Retorna el cliente en forma de DTO que se acaba de guardar en la base de datos
		return ClienteMapper.mapToClienteDto(updatedCliente);
	}

	@Override
	public void deleteCliente(Integer idCliente) {
		Cliente cliente = clienteRepository.findById(idCliente).orElse(null);
		
		clienteRepository.deleteById(idCliente);
	}
	
	
	//Las busquedas estandarizadas
	@Override
    public List<ClienteDto> buscaClientesByNombre(String nombreBusca) {
        
        // 1. Llama al Repository usando el método generado por Spring Data JPA
        List<Cliente> clientes = clienteRepository.findByNombreclienteContainingIgnoreCase(nombreBusca);
        
        // 2. Mapea la lista de entidades (Cliente) a la lista de DTOs (ClienteDto)
        return clientes.stream()
                .map(ClienteMapper::mapToClienteDto)
                .collect(Collectors.toList());
    }
	
	@Override
	public ClienteDto registerClienteWithUser(ClienteRegistroRequest request) {
        
        //1. Mapear al DTO que auth-service espera para el registro de cliente
        RegistroRequestDto authRequest = new RegistroRequestDto();
        authRequest.setUsername(request.getUsername());
        authRequest.setPassword(request.getPassword());
        //El idPerfil no se necesita aquí, porque /registrar/cliente ya lo fija a 5 (Cliente)
        
        //2. Llamar a auth-service para crear el usuario
        UsuarioResponseDto userResponse = authClient.registerCliente(authRequest);

        //3. Crear el DTO del Cliente (incluyendo el ID de usuario devuelto)
        ClienteDto clienteDto = new ClienteDto();
        clienteDto.setNombrecliente(request.getNombrecliente());
        clienteDto.setTelefono(request.getTelefono());
        clienteDto.setCorreo(request.getCorreo());
        clienteDto.setIdUsuario(userResponse.getId());

        //4. Guardar el Cliente localmente (reutilizando el método existente)
        return createCliente(clienteDto);
    }	
	
	
	@Override
    public ClienteDto getClienteByUserId(Integer idUsuario) { // <-- ¡NUEVO!
        
        // 1. Buscar la entidad por el idUsuario
        Cliente cliente = clienteRepository.findByIdUsuario(idUsuario)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID de Usuario: " + idUsuario));
        
        // 2. Mapear a DTO y retornar
        return ClienteMapper.mapToClienteDto(cliente);
    }	
	

}
