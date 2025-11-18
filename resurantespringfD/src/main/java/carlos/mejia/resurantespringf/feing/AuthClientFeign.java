package carlos.mejia.resurantespringf.feing;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import carlos.mejia.resurantespringf.dto.RegistroRequestDto;
import carlos.mejia.resurantespringf.dto.UsuarioResponseDto;

@FeignClient(name = "authservicio")
public interface AuthClientFeign {
	@PostMapping("/api/auth/registrar/cliente")
    UsuarioResponseDto registerCliente(@RequestBody RegistroRequestDto request);
	
	@GetMapping("/api/auth/estatus/{username}")
    Integer getEstatusByUsername(
        @RequestHeader("Authorization") String token, // CRÍTICO: Reenviar el token de seguridad
        @PathVariable("username") String username
    );		
}
