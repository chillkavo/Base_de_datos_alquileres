package com.miempresa.alquileres.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.miempresa.alquileres.model.Equipo;
import com.miempresa.alquileres.repository.EquipoRepository;
import com.miempresa.alquileres.service.EquipoService;

@Service
public class EquipoServiceImpl implements EquipoService {

    @Autowired
    private EquipoRepository equipoRepository;

    @Override
    public List<Equipo> obtenerTodos() {
        return equipoRepository.findAll();
    }

    @Override
    public void guardar(Equipo equipo){
        equipoRepository.save(equipo);
    }

    @Override
    public List<Equipo> obtenerPorEmpresa(Long empresaId){
        return equipoRepository.findByEmpresaId(empresaId);
    }

    @Override
    public List<Equipo> obtenerPorProveedor(Long proveedorId){
        return equipoRepository.findByProveedorId(proveedorId);
    }    
    
 @Override
public List<Equipo> buscarUniversal(String campo, String operador, String valor) {
    return switch (campo) {
        case "tipo" -> operador.equals("=") ? 
            equipoRepository.findByTipo(valor) :
            operador.equals("contiene") ? equipoRepository.findByTipoContaining(valor) : List.of();

        case "estado" -> operador.equals("=") ? 
            equipoRepository.findByEstado(valor) :
            operador.equals("contiene") ? equipoRepository.findByEstadoContaining(valor) : List.of();

        case "serial" -> operador.equals("=") ? 
            equipoRepository.findBySerial(valor) :
            operador.equals("contiene") ? equipoRepository.findBySerialContaining(valor) : List.of();

        case "placa" -> operador.equals("=") ? 
            equipoRepository.findByPlaca(valor) :
            operador.equals("contiene") ? equipoRepository.findByPlacaContaining(valor) : List.of();

        case "fechaDeAdquisicion" -> {
            try {
                LocalDate fecha = LocalDate.parse(valor);
                yield equipoRepository.findByFechaDeAdquisicion(fecha);
            } catch (Exception e) {
                yield List.of();
            }
        }

        case "modalidadDeAdquisicion" -> operador.equals("=") ? 
            equipoRepository.findByModalidadDeAdquisicion(valor) :
            operador.equals("contiene") ? equipoRepository.findByModalidadDeAdquisicionContaining(valor) : List.of();

        case "serialRemisionDePoveedor" -> operador.equals("=") ? 
            equipoRepository.findByRemisionDeProveedor(valor) :
            operador.equals("contiene") ? equipoRepository.findByRemisionDeProveedorContaining(valor) : List.of();

        default -> List.of();
    };
}


}
