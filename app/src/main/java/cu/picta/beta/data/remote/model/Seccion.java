package cu.picta.beta.data.remote.model;

import java.util.List;
import java.util.Objects;

public record Seccion(
        boolean activo, String estilo, String fecha, String fecha_fin,
        String fecha_ini, List<FiltroSeccion> filtros, int id, String nombre,
        int prioridad) {
    public Seccion {
        Objects.requireNonNull(estilo);
        Objects.requireNonNull(fecha);
        Objects.requireNonNull(fecha_fin);
        Objects.requireNonNull(fecha_ini);
        Objects.requireNonNull(filtros);
        Objects.requireNonNull(nombre);
    }
}
