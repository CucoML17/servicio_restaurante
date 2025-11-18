package carlos.mejia.resurantespringf.dto;

import lombok.Data;

@Data
public class ClienteRegistroRequest {
    
    //Campos del Cliente
    private String nombrecliente;
    private String telefono;        
    private String correo;
    
    //Campos del Usuario (solo para el registro)
    private String username;
    private String password;
}
