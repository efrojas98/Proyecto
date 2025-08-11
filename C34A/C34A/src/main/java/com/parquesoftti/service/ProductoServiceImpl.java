package com.parquesoftti.C34A.service;

import java.util.List;

import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import com.parquesoftti.C34A.model.Producto;
import com.parquesoftti.C34A.repository.ProductoRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductoServiceImpl implements ProductoService {
    
    private final ProductoRepository productoRepository;

    @Transactional(readOnly = true)
    public Producto findById(Long id){
       if(id == null){
        throw new RuntimeException("El id no puede ser nulo");
       }   
        return productoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("El producto no existe"));
    }

    @Transactional(readOnly = true)
    public List<Producto> findAll(){
        return productoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Producto findByNombre(String nombre){
       
        if(nombre == null || nombre.isEmpty() || nombre.isBlank()){
            throw new RuntimeException("El nombre no puede ser nulo o vacio");
        }
   
        return productoRepository.findByNombre(nombre).orElse(null);
    }

    @Transactional(readOnly = false, rollbackFor = RuntimeException.class)
    public Producto update(Producto producto,Long id){
        Producto productoExistente = findById(id);

        if(productoExistente == null){
            throw new RuntimeException("El producto no existe");
        }

      if(producto.getNombre() != null && !producto.getNombre().isEmpty() && !producto.getNombre().isBlank()){
        productoExistente.setNombre(producto.getNombre());
        }

        if(producto.getTelefono() != null && !producto.getTelefono().isEmpty() && !producto.getTelefono().isBlank()){
            productoExistente.setTelefono(producto.getTelefono());
        }

        return  productoRepository.save(productoExistente);
    }

    @Transactional(readOnly = false, rollbackFor = RuntimeException.class)
    public void delete(Long id){
        Producto producto = findById(id);
        if(producto == null){
            throw new RuntimeException("El producto no existe");
        }
        clienteRepository.delete(producto);
    }

    @Transactional(readOnly = false, rollbackFor = RuntimeException.class)
    public Producto save(Producto producto) {
       
       Producto productotmp = new Producto();
       productotmp.setNombre(producto.getNombre());
       productotmp.setPrecio(producto.getPrecio());
       productotmp.setStock(producto.getStock());

        return productoRepository.save(productotmp);
    }
}