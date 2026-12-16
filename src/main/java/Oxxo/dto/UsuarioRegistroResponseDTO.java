package Oxxo.dto;

public class UsuarioRegistroResponseDTO {
    private Long id;
    private String nombre;
    private String email;
    private String mensaje;

    public UsuarioRegistroResponseDTO(
            Long id,
            String nombre,
            String email,
            String mensaje) {


    this.id = id;
    this.nombre = nombre;
    this.email = email;
    this.mensaje = mensaje;
    }
    public Long getId(){
    return id;
    }
    public String getNombre(){
    return nombre;
    }
    public String getEmail(){
    return email;
    }
    public String getMensaje(){
    return mensaje;
    }
}
