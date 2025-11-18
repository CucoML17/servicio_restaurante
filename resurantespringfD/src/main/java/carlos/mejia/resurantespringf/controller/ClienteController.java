package carlos.mejia.resurantespringf.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import carlos.mejia.resurantespringf.dto.ClienteDto;
import carlos.mejia.resurantespringf.dto.ClienteRegistroRequest;
import carlos.mejia.resurantespringf.service.ClienteService;
import lombok.AllArgsConstructor;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/cliente")
public class ClienteController {
	
	//Inyección de dependencias
	private ClienteService clienteService;
	
	//Construir el REST API para agregar un Cliente
	@PostMapping("/guardar")
	public ResponseEntity<ClienteDto> crearCliente(@RequestBody ClienteDto clienteDto){
		
		ClienteDto guardarCliente = clienteService.createCliente(clienteDto);
		
		return new ResponseEntity<> (guardarCliente, HttpStatus.CREATED);
	}
	
	
	@GetMapping("/buscaid/{id}")
	public ResponseEntity<ClienteDto> getClienteById(@PathVariable("id") Integer idCliente){
		ClienteDto clienteEncontrado = clienteService.getClienteById(idCliente);
		
		return ResponseEntity.ok(clienteEncontrado);		
	}
	
	//Ojo cuidado cuando retornas listas; es doble <<>> ;-;
	@GetMapping("/listat")
	public ResponseEntity<List<ClienteDto>> getAllCliente(){
		
		List<ClienteDto> listaClientes = clienteService.getAllCliente();
		return ResponseEntity.ok(listaClientes);
		
	}
	
	
	//Para el Update
	@PutMapping("/actualizar/{id}")
	public ResponseEntity<ClienteDto> updateCliente(@PathVariable("id") Integer idCliente,
			@RequestBody ClienteDto updateCliente){
		
		ClienteDto clienteDto = clienteService.updateCliente(idCliente, updateCliente);
		
		return ResponseEntity.ok(clienteDto);
		
	}
	
	//Para el delete
	@DeleteMapping("/eliminar/{id}")
	public ResponseEntity<String> updateCliente(@PathVariable("id") Integer idCliente){
		clienteService.deleteCliente(idCliente);
		
		return ResponseEntity.ok("Registro eliminado");
	
	}
	
	//Para buscar
	@GetMapping("/busca")
    public ResponseEntity<List<ClienteDto>> searchClientes(
            @RequestParam(name = "nombre") String nombreFiltro) {
        
        List<ClienteDto> listaClientes = clienteService.buscaClientesByNombre(nombreFiltro);
        return ResponseEntity.ok(listaClientes);
    }
	
	@PostMapping("/registro")
    public ResponseEntity<ClienteDto> registerCliente(@RequestBody ClienteRegistroRequest request) {
        try {
            ClienteDto nuevoCliente = clienteService.registerClienteWithUser(request);
            return new ResponseEntity<>(nuevoCliente, HttpStatus.CREATED);
        } catch (Exception e) {
            // Manejo genérico de errores (ej. Username ya existe o Feign falló)
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }	
	
	
	@GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<ClienteDto> getClienteByUserId(@PathVariable("idUsuario") Integer idUsuario) {
        
        ClienteDto clienteEncontrado = clienteService.getClienteByUserId(idUsuario);
        
        return ResponseEntity.ok(clienteEncontrado);
    }	
	
	
}
