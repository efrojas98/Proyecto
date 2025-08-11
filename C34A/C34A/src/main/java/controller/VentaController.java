package com.parquesoftti.C34A.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.parquesoftti.C34A.model.Venta;
import com.parquesoftti.C34A.service.VentaService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/venta")
@AllArgsConstructor
public class VentaController {
    

    private final VentaService ventaService;
    
   @GetMapping("/{id}")
   public ResponseEntity<Venta> findById(@PathVariable Long id){
        return ResponseEntity.ok(ventaService.findById(id));
   }


   @GetMapping
   public ResponseEntity<List<Venta>> findAll(){
      return ResponseEntity.ok(ventaService.findAll());
   }

   
   @GetMapping("/nombre/{nombre}")
   public ResponseEntity<Venta> findByNombre(@PathVariable String nombre){
      return ResponseEntity.ok(ventaService.findByNombre(nombre));
   }



     @DeleteMapping("/{id}")
     public ResponseEntity<Void> delete(@PathVariable Long id){
          ventaService.delete(id);
          return ResponseEntity.noContent().build();
     }

     @PostMapping
     public ResponseEntity<Venta> save(@RequestBody Venta venta){
          return ResponseEntity.ok(ventaService.save(venta));
     }

     @PutMapping("/{id}")
     public ResponseEntity<Venta> update(@RequestBody Venta venta,@PathVariable Long id){
          return ResponseEntity.ok(ventaService.update(venta,id));
     }


}