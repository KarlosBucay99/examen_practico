package com.carlosbucay.service;

import com.carlosbucay.models.ObjetoInversion;
import com.carlosbucay.models.OptimizacionResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OptimizadorService {

    public OptimizacionResponse optimizar(int capacidad, List<ObjetoInversion> objetos) {
        int n = objetos.size();
        int[][] dp = new int[n + 1][capacidad + 1];

        for (int i = 1; i <= n; i++) {
            ObjetoInversion obj = objetos.get(i - 1);
            for (int w = 0; w <= capacidad; w++) {
                if (obj.getPeso() > w) {
                    dp[i][w] = dp[i - 1][w];
                } else {
                    dp[i][w] = Math.max(dp[i - 1][w], dp[i - 1][w - obj.getPeso()] + obj.getGanancia());
                }
            }
        }

        List<String> seleccionados = new ArrayList<>();
        int w = capacidad;
        int peso_total = 0;
        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                ObjetoInversion obj = objetos.get(i - 1);
                seleccionados.add(0, obj.getNombre());
                w -= obj.getPeso();
                peso_total += obj.getPeso();
            }
        }

        int ganancia_total = dp[n][capacidad];
        return new OptimizacionResponse(seleccionados, ganancia_total, peso_total);
    }
}
