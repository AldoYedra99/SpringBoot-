package Oxxo.controller.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

import java.util.Optional;

import Oxxo.model.Producto;
import Oxxo.repository.ProductoRepository;
import Oxxo.service.ProductoService;

@ExtendWith(MockitoExtension.class)
public class ProductoServiceTest {

    @Mock
    private ProductoRepository repository;

    @InjectMocks
    private ProductoService service;

    @Test
    void buscarPorId_ProductoExistente(){

        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Coca Cola");

        when(repository.findById(1L))
                .thenReturn(Optional.of(producto));

        Producto resultado = service.buscarProductoPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Coca Cola",resultado.getNombre());

        verify(repository, times(1)).findById(1L);
    }

    @Test
    void buscarPorId_ProductoNoExistente() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.buscarProductoPorId(99L)
        );

        assertEquals(
                "Producto no encontrado",
                exception.getMessage()
        );

        verify(repository, times(1)).findById(99L);
    }
}
