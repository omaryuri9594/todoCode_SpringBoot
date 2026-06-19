package com.odontologo.springOdontoTpIntegrador.logica;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;
@Getter
@Setter

public class Pacientes {
    private  int id;
    private String nombre;
    private String apellido;
    private LocalDate fech_nac;


    public Pacientes() {
    }

    public Pacientes(int id, String nombre, String apellido, LocalDate fech_nac) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fech_nac = fech_nac;
    }
}
