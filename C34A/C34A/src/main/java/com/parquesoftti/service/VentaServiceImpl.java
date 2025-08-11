package com.parquesoftti.C34A.service;
import java.time.LocalDateTime;
import java.util.List;


import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import com.parquesoftti.C34A.model.Venta;
import com.parquesoftti.C34A.repository.VentaRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class VentaServiceImpl implements VentaService {
    
    private final VentaRepository ventaRepository;

    @Transactional(readOnly = true)
    public Venta findById(Long id){
       if(id == null){
        throw new RuntimeException("El id no puede ser nulo");
       }   
        return ventaRepository.findById(id).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<Venta> findAll(){
        return ventaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Venta findByNombre(LocalDateTime fecha){
       
        if(fecha != null){
            throw new RuntimeException("La fecha no puede ser nulo o vacio");
        }
   
        return ventaRepository.findByNombre(fecha).orElse(null);
    }

    @Transactional(readOnly = false, rollbackFor = RuntimeException.class)
    public Venta update(Venta venta,Long id){
        boolean ventaExistente = ventaRepository.existsById(id);

        if(!ventaExistente){
            throw new RuntimeException("La venta no existe");
        }
        return  ventaRepository.findByFecha.save(venta);
    }

    @Transactional(readOnly = false, rollbackFor = RuntimeException.class)
    public void delete(Long id){
        Venta venta = findById(id);
        if(venta == null){
            throw new RuntimeException("La venta no existe");
        }
        ventaRepository.delete(venta);
    }

    @Transactional(readOnly = false, rollbackFor = RuntimeException.class)
    public Venta save(Venta venta) {
       
       Venta venta = new Venta();
       venta.setNombre(venta.getNombre());
       venta.setTelefono(venta.getTelefono());

        return ventaRepository.save(venta);
    }
}