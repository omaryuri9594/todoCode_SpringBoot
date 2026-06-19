package com.odontologo.springOdontoTpIntegrador.controller;

import com.odontologo.springOdontoTpIntegrador.logica.Pacientes;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

@RestController

public class ControllerPaciente {
    @GetMapping("/pacientes")
@ResponseBody
    public List<Pacientes> mostrarPacientes(){


        List<Pacientes> listPc = new ArrayList<Pacientes>();

        listPc.add(new Pacientes(1,"Oscar","Mendoza", LocalDate.of(1975,1,16)));
        listPc.add(new Pacientes(12,"Abigail","Perreira", LocalDate.of(1993,2,12)));
        listPc.add(new Pacientes(5,"Carter","Palacios", LocalDate.of(2012,6,17)));
        listPc.add(new Pacientes(10,"Oscar","Mendoza", LocalDate.of(2015,12,1)));
        listPc.add(new Pacientes(21,"Oscar","Mendoza", LocalDate.of(1991,6,25)));
        listPc.add(new Pacientes(111,"Oscar","Mendoza", LocalDate.of(1988,9,23)));
        return  listPc;

    }

    @GetMapping("/pacientes/menores")
    @ResponseBody
    public List<Pacientes> verPacientesMenores(){
        List<Pacientes> listPc = new ArrayList<>();
        listPc.add(new Pacientes(1,"Oscar","Mendoza", LocalDate.of(1975,1,16)));
        listPc.add(new Pacientes(12,"Abigail","Perreira", LocalDate.of(1993,2,12)));
        listPc.add(new Pacientes(5,"Carter","Palacios", LocalDate.of(2012,6,17)));
        listPc.add(new Pacientes(10,"Oscar","Mendoza", LocalDate.of(2015,12,1)));
        listPc.add(new Pacientes(21,"Oscar","Mendoza", LocalDate.of(1991,6,25)));
        listPc.add(new Pacientes(111,"Oscar","Mendoza", LocalDate.of(1988,9,23)));


        //CREAR LISTA PARA GUARDAR MENORES
        List<Pacientes> listaMenores = new ArrayList<Pacientes>();
        //RECORREMOS NUESTRA LISTA
       for(Pacientes pac:listPc){
        LocalDate hoy = LocalDate.now();

        //Calculo de periodo entre la  fecha de nacimiento del paciente y la fecha actual
    Period cant_anio = Period.between(pac.getFech_nac(),hoy );

    if(cant_anio.getYears() < 18){
        System.out.println("cantida anios "+ cant_anio.getYears());
        listaMenores.add(pac);
    }

}
return listaMenores;
    }

}
