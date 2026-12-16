package Oxxo.dto;

import java.util.Set;

public class UsuarioRolesDTO {

    private Long id;
    private String nombre;
    private Set<String> roles;

    public UsuarioRolesDTO(
            Long id,
            String nombre,
            Set<String> roles){

        this.id = id;
        this.nombre = nombre;
        this.roles = roles;
    }
    public Long getId(){
        return id;
    }
    public String getNombre(){
        return nombre;
    }
    public Set<String> getRoles(){
        return roles;
    }
}
