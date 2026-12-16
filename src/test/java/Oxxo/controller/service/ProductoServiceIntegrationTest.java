package Oxxo.controller.service;

import Oxxo.dto.ProductoDTO;
import Oxxo.model.Producto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import Oxxo.service.ProductoService;

@SpringBootTest
public class ProductoServiceIntegrationTest {

    @Autowired
    private ProductoService productoService;

    @Test
    void listarProductos_DeberiaRetornarLista(){

        List<ProductoDTO> productos =
                productoService.obtenerProductos();

        assertNotNull(productos);
    }
}
