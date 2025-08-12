package com.miempresa.alquileres.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.miempresa.alquileres.model.Equipo;
import com.miempresa.alquileres.model.Proveedor; 
import com.miempresa.alquileres.service.EquipoService;
import com.miempresa.alquileres.service.ProveedorService; 




@Controller
public class ProveedorController {

    @Autowired
    private ProveedorService proveedorService;

    @Autowired
    private EquipoService equipoService;

    @GetMapping("/menu_proveedores")
    public String verListaProveedores(Model model){
        List<Proveedor> proveedores = proveedorService.listarTodos();
        model.addAttribute("proveedores", proveedores);
        return "menu_proveedores";
    }

    @GetMapping("/proveedor/{id}/equipos")
    public String verEquiposPorProveedor(@PathVariable Long id, Model model){
        Proveedor proveedor = proveedorService.ObtenerPorId(id);
        List <Equipo> equipos = equipoService.obtenerPorEmpresa(id);
        model.addAttribute("proveedor", proveedor);
        model.addAttribute("equipos", equipos);
        return "equipos_por_proveedor";

    }
}
