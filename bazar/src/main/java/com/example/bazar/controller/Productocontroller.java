
package com.example.bazar.controller;

import com.example.bazar.model.Producto;
import com.example.bazar.service.IProductoService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Productocontroller {
    
    
    @Autowired
    private IProductoService productoservice;
    
    
    @GetMapping("/productos")
    public List<Producto> getProductos()
    {
        return productoservice.getProductos();
    }
    
    @PostMapping ("/productos/crear")
    public String SaveProducto(@RequestBody Producto producto)
    {
        productoservice.SaveProducto(producto);
        return "Producto guardado exitosamente";
    }
    
    
    @GetMapping("/productos/{id}")
    public Producto findProducto(@PathVariable Long id)
    {
        return productoservice.findProducto(id);
      
    }
    
     @DeleteMapping("productos/eliminar/{id}")
    public String deteleProducto(@PathVariable Long id)
    {
        productoservice.deleteProducto(id);
        return "Producto eliminado exitosamente";
        
    }
    
    
     @PutMapping("productos/editar/{id}")
    public Producto editProducto(@PathVariable Long id, @RequestBody Producto producto) {
     
     productoservice.editProducto(id, producto);
    return productoservice.findProducto(id);
    }
    
    
    
     @GetMapping("productos/falta_stock")
    public List<Producto> faltaStock() {
        // Trae todos los productos y filtra los que tienen cantidad < 5
        List<Producto> productos = productoservice.getProductos();
        List<Producto> productosBajoStock = new ArrayList<>();

        for (Producto p : productos) {
            if (p.getCantidad_disponible() < 5) {
                productosBajoStock.add(p);
            }
        }

        return productosBajoStock;
    }

    
}
