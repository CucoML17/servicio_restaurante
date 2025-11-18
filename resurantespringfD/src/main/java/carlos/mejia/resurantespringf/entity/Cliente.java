package carlos.mejia.resurantespringf.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="cliente")
public class Cliente {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer idcliente;
	
	
	@Column(name="nombrecliente")
    private String nombrecliente;
	
	@Column(name="telefono")
    private String telefono;		
	
	@Column(name="correo")
    private String correo;

	
	//Nuevo elemento
	@Column(name="id_usuario", unique = true, nullable = false)
    private Integer idUsuario;	


}
