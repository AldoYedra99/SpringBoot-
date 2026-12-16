package Oxxo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import Oxxo.security.JwtAuthenticationFilter;
import Oxxo.security.UsuarioDetailsService;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

   @Bean
   public SecurityFilterChain securityFilterChain(
           HttpSecurity http,
           JwtAuthenticationFilter jwtFilter,
           DaoAuthenticationProvider daoAuthenticationProvider)
           throws Exception{

       http
               .csrf(csrf -> csrf.disable())
               .sessionManagement(session -> session
                       .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
               )
               .authenticationProvider(daoAuthenticationProvider)

               .authorizeHttpRequests(auth -> auth
                       .requestMatchers(
                               HttpMethod.GET,
                               "/productos",
                               "/productos/con-usuario",
                                       "/productos/**"
                       ).permitAll()
                       .requestMatchers(
                               HttpMethod.POST,
                               "/auth/registro",
                               "/auth/login"
                       ).permitAll()

                       .requestMatchers("/admin/**")
                       .hasRole("ADMIN")

                       .anyRequest().authenticated()
               )
               .addFilterBefore(
                       jwtFilter,
                       UsernamePasswordAuthenticationFilter.class);
       return http.build();

   }

   @Bean
    public  AuthenticationManager authenticationManager(
            DaoAuthenticationProvider provider){

       return new ProviderManager(provider);
   }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }
}
