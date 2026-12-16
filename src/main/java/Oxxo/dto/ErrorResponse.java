package Oxxo.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class ErrorResponse {
    private LocalDateTime fecha;
    private int status ;
    private String error;
    private String mensaje;
    private Map<String, String> detalles;

    public ErrorResponse(){
    }

    public ErrorResponse(
            LocalDateTime fecha,
            int status,
            String error,
            String mensaje,
            Map<String, String> detalles){

        this.fecha = fecha;
        this.status = status;
        this.error = error;
        this.mensaje = mensaje;
        this.detalles = detalles;
    }

    public LocalDateTime getFecha(){
        return fecha;
    }

    public int getStatus(){
        return status;
    }

    public String getError(){
        return error;
    }

    public String getMensaje(){
        return mensaje;
    }

    public Map<String, String> getDetalles(){
        return detalles;
    }
}
