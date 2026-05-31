package com.espe.inventario.controller;

import com.espe.inventario.model.Hardware;
import com.espe.inventario.service.HardwareService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/hardware")
public class HardwareController {

    private final HardwareService hardwareService;

    public HardwareController(HardwareService hardwareService) {
        this.hardwareService = hardwareService;
    }

    @GetMapping("/imperativo")
    public ResponseEntity<Map<String,Object>> imperativo(){

        long inicio = System.currentTimeMillis();

        List<Hardware> datos =
                hardwareService.procesarImperativo();

        long fin = System.currentTimeMillis();

        long totalMs = fin - inicio;

        Map<String,Object> response = new HashMap<>();

        response.put("datos",datos);
        response.put("tiempoEjecucionMs",totalMs);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/funcional")
    public ResponseEntity<Map<String,Object>> funcional(){

        long inicio = System.currentTimeMillis();

        List<Hardware> datos =
                hardwareService.procesarFuncional();

        long fin = System.currentTimeMillis();

        long totalMs = fin - inicio;

        Map<String,Object> response = new HashMap<>();

        response.put("datos",datos);
        response.put("tiempoEjecucionMs",totalMs);

        return ResponseEntity.ok(response);
    }
}