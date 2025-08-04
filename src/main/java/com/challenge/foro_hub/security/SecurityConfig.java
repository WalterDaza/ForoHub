package com.challenge.foro_hub.security;

import com.challenge.foro_hub.model.enums.Permission;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private AuthenticationProvider authenticationProvider;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) //Cross-site request Forgery se deshabilita ya que la seguridad se va a manejar por tokens
                .sessionManagement(sessionManager ->
                        sessionManager.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) //Deshabilitar las sesiones Spring Security no guardará el estado del usuario en una sesión.
                .authenticationProvider(authenticationProvider) //Obtiene los detalles del usuario (UserDetailsService) y Verifica la contraseña codificada (PasswordEncoder). que fue configurado en ApplicationConfig
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(authConfig -> { //Manejo de rutas con sus autorizaciones (privada - publica)

                    //RUTAS PUBLICAS
                    authConfig.requestMatchers(HttpMethod.POST, "/auth/login").permitAll(); //Se indica que a la ruta Login es publica
                    authConfig.requestMatchers(HttpMethod.POST, "/auth/register").permitAll();
                    authConfig.requestMatchers(HttpMethod.GET, "/auth/public-access").permitAll();
                    authConfig.requestMatchers("/error").permitAll();

                    //RUTAS PRIVADAS
                    authConfig.requestMatchers(HttpMethod.POST,"/cursos").hasAuthority(Permission.CREATE_ONE_CURSO.name()); //Se asigna el permiso que se debe tener para acceder
                    authConfig.requestMatchers(HttpMethod.POST,"/topicos").hasAuthority(Permission.CREATE_ONE_TOPICO.name());
                    authConfig.requestMatchers(HttpMethod.GET, "/topicos").hasAuthority(Permission.LIST_TOPICOS.name());
                    authConfig.requestMatchers(HttpMethod.GET, "/topicos/*").hasAuthority(Permission.BY_ID_TOPICO.name());
                    authConfig.requestMatchers(HttpMethod.PUT, "/topicos/*").hasAuthority(Permission.UPDATE_TOPICO.name());

                    authConfig.anyRequest().denyAll(); //Cual otra ruta que no este especificada se negará el acceso
                });
        return http.build();

    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
