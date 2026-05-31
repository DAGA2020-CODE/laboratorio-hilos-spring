package com.espe.inventario.service;

import com.espe.inventario.model.Hardware;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HardwareService {

    private final List<Hardware> hardwareList = new ArrayList<>();

    public HardwareService() {

        for(int i=1;i<=1000;i++) {

            hardwareList.add(
                    new Hardware(
                            (long)i,
                            "Equipo " + i,
                            (i%2==0 ? "Laptop" : "Desktop"),
                            500.0 + i
                    )
            );
        }
    }

    public List<Hardware> procesarImperativo() {

        List<Hardware> resultado = new ArrayList<>();

        int contador = 0;

        for(Hardware h : hardwareList){

            if(contador < 500){

                try{

                    Thread.sleep(1);

                }catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                }


            }

            if(h.getPrecio() > 800){
                resultado.add(h);
            }

            contador++;
        }

        return resultado;
    }

    public List<Hardware> procesarFuncional() {

        final int[] contador = {0};

        return hardwareList.stream()
                .filter(h -> {

                    if(contador[0] < 500){
                        try{
                            Thread.sleep(1);
                        }catch (InterruptedException e){
                            Thread.currentThread().interrupt();
                        }
                    }

                    contador[0]++;

                    return h.getPrecio() > 800;
                })
                .collect(Collectors.toList());
    }
}