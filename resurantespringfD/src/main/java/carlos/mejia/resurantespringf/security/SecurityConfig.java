package carlos.mejia.resurantespringf.security;

import lombok.RequiredArgsConstructor;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;


@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;
    
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        
        //Permite cualquier origen (el equivalente a @CrossOrigin("*"))
        configuration.setAllowedOrigins(Arrays.asList("*")); 
        
        //Permite los métodos que usas (GET, POST, PUT, DELETE, y CRUCIAL: OPTIONS)
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        
        //header Authorization y Content-Type
        configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type")); 
        
        //Permite enviar cookies (aunque JWT no las usa directamente, es buena práctica)
        configuration.setAllowCredentials(false); 

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        //Aplica esta configuración a todas las rutas
        source.registerCorsConfiguration("/**", configuration); 
        return source;
    }
    

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
		    //Aplicar la configuración CORS
		    .cors(cors -> cors.configurationSource(corsConfigurationSource()))        
            //1. Deshabilitar CSRF (necesario para APIs REST sin sesiones)
            .csrf(csrf -> csrf.disable())
            
            //2. Configurar las reglas de autorización
            .authorizeHttpRequests(auth -> auth

            	//Todos
            	.requestMatchers("/api/cliente/guardar").permitAll()
            	.requestMatchers("/api/cliente/registro").permitAll()
            	
            	
            	//Cliente
            	.requestMatchers("/api/cliente/buscaid/**").hasAnyAuthority("Cliente", "Mesero", "Cajero", "Supervisor","Administrador")
            	.requestMatchers("/api/cliente/listat").hasAnyAuthority("Cajero", "Mesero", "Supervisor","Administrador")
            	.requestMatchers("/api/cliente/actualizar/**").hasAnyAuthority("Cliente", "Supervisor","Administrador")
            	.requestMatchers("/api/cliente/eliminar/**").hasAnyAuthority("Supervisor","Administrador")
            	.requestMatchers("/api/cliente/busca").hasAnyAuthority("Cajero", "Mesero", "Supervisor","Administrador")
            	
            	
                .anyRequest().authenticated()
            )
            
            //3. Establecer la política de sesión a STATELESS (CRUCIAL para JWT)
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            
            //4. Añadir nuestro filtro JWT antes del filtro estándar de Spring
            .addFilterBefore(
                    jwtAuthFilter, 
                    UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}