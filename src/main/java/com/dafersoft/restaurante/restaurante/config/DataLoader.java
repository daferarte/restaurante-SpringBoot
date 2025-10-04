package com.dafersoft.restaurante.restaurante.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.dafersoft.restaurante.restaurante.entities.TipoDescuento;
import com.dafersoft.restaurante.restaurante.repositories.TipoDescuentoRespository;

@Component //Le dice a spring que gestione esta clase.
public class DataLoader implements CommandLineRunner {
    private final TipoDescuentoRespository tipoDescuentoRespository;

    public DataLoader(TipoDescuentoRespository tipoDescuentoRespository){
        this.tipoDescuentoRespository = tipoDescuentoRespository;
    }

    @Override
    public void run(String... args) throws Exception{
        // Este codigo se ejecuta una vez que la aplicacion inicie
        if(tipoDescuentoRespository.count() == 0){
            TipoDescuento general = new TipoDescuento();
            general.setNombre_descuento("General");
            general.setPorcentaje_descuento(0.0);

            TipoDescuento estudiante = new TipoDescuento();
            estudiante.setNombre_descuento("Estudiante");
            estudiante.setPorcentaje_descuento(15.0);

            tipoDescuentoRespository.save(general);
            tipoDescuentoRespository.save(estudiante);
            System.out.println("Tipos de descuentos cargados en la base de datos");
        }
    }
}
