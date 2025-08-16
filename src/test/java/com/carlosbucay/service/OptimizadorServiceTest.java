package com.carlosbucay.service;

import com.carlosbucay.models.ObjetoInversion;
import com.carlosbucay.models.OptimizacionResponse;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class OptimizadorServiceTest {

    private final OptimizadorService service = new OptimizadorService();

    @Test
    void testCasoExito() {
        var objetos = Arrays.asList(
            crear("A", 2000, 1500),
            crear("B", 4000, 3500),
            crear("C", 5000, 4000),
            crear("D", 3000, 2500)
        );
        OptimizacionResponse resp = service.optimizar(10000, objetos);
        assertEquals(7500, resp.getGanancia_total());
        assertEquals(9000, resp.getPeso_total());
        assertTrue(resp.getSeleccionados().containsAll(Arrays.asList("B", "C")));
    }

    @Test
    void testCapacidadCero() {
        var objetos = Arrays.asList(crear("A", 1000, 1000));
        OptimizacionResponse resp = service.optimizar(0, objetos);
        assertEquals(0, resp.getGanancia_total());
        assertEquals(0, resp.getPeso_total());
        assertTrue(resp.getSeleccionados().isEmpty());
    }

    @Test
    void testListaVacia() {
        OptimizacionResponse resp = service.optimizar(1000, Collections.emptyList());
        assertEquals(0, resp.getGanancia_total());
        assertEquals(0, resp.getPeso_total());
        assertTrue(resp.getSeleccionados().isEmpty());
    }

    private ObjetoInversion crear(String nombre, int peso, int ganancia) {
        ObjetoInversion obj = new ObjetoInversion();
        obj.setNombre(nombre);
        obj.setPeso(peso);
        obj.setGanancia(ganancia);
        return obj;
    }
}
