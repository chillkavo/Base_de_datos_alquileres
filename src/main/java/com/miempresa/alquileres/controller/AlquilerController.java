package com.miempresa.alquileres.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.miempresa.alquileres.model.Alquiler;
import com.miempresa.alquileres.service.AlquilerService;

@Controller
public class AlquilerController {

    @Autowired
    private AlquilerService alquilerService;

    @GetMapping("/alquileres")
    public String listarAlquileres(Model model) {
        List<Alquiler> listaAlquiler = alquilerService.obtenerTodos();
        model.addAttribute("alquileres", listaAlquiler);
        return "alquileres";
    }

    @GetMapping("/alquileres/empresa/{empresaId}")
    public String listarAlquileresPorEmpresa(@PathVariable Long empresaId, Model model) {
        model.addAttribute("alquileres", alquilerService.obtenerAlquileresPorEmpresa(empresaId));
        model.addAttribute("empresaId", empresaId);
        return "alquileres_por_empresa";
    }



}

