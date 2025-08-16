package com.carlosbucay.optimizador;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OptimizadorApplication {
    public static void main(String[] args) {
        SpringApplication.run(OptimizadorApplication.class, args);
    }
}
package com.carlosbucay.controller;

import com.carlosbucay.models.OptimizacionRequest;
import com.carlosbucay.models.OptimizacionResponse;
import com.carlosbucay.service.OptimizadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class OptimizadorController {

    @Autowired
    private OptimizadorService optimizadorService;

    @PostMapping("/optimizar")
    public OptimizacionResponse optimizar(@RequestBody OptimizacionRequest request) {
        return optimizadorService.optimizar(request.getCapacidad(), request.getObjetos());
    }
}
