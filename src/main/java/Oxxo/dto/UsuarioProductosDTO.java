package Oxxo.dto;

import java.util.List;

public class UsuarioProductosDTO {

    private Long id;
    private String nombre;
    private List<ProductoResumenDTO> productos;

    public UsuarioProductosDTO(
            Long id,
            String nombre,
            List<ProductoResumenDTO> productos){

        this.id = id;
        this.nombre = nombre;
        this.productos = productos;
    }

    public Long getId(){
        return id;
    }
    public String getNombre(){
        return nombre;
    }
    public List<ProductoResumenDTO> getProductos(){
        return  productos;
    }
}
