package Oxxo.dto;

import java.math.BigDecimal;

public class ProductoResponseDTO {

    private Long id;
    private String nombre;
    private BigDecimal precio;
    private int usuarioId;
    private String usuarioNombre;

    public ProductoResponseDTO(
            Long id,
            String nombre,
            BigDecimal precio,
            int usuarioId,
            String usuarioNombre){

        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.usuarioId = usuarioId;
        this.usuarioNombre = usuarioNombre;
    }

    public Long getId(){
        return id;
    }

    public String getNombre(){
        return nombre;
    }

    public BigDecimal getPrecio(){
        return precio;
    }

    public int getUsuarioId(){
        return usuarioId;
    }
    public String getUsuarioNombre(){
        return usuarioNombre;
    }
}
