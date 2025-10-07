package com.example.bazar.service;

import com.example.bazar.model.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.bazar.repository.ProductoRepository;

import java.util.List;
import org.springframework.stereotype.Service;

 @Service
public class ProductoService implements  IProductoService{

    @Autowired
    private ProductoRepository productorepository;



    @Override
    public List<Producto> getProductos() {
        List<Producto> listaproductos= productorepository.findAll();
        return listaproductos;
    }

    @Override
    public void SaveProducto(Producto producto) {

        productorepository.save(producto);

    }

    @Override
    public void deleteProducto(Long id) {

        productorepository.deleteById(id);

    }

    @Override
    public Producto findProducto(Long id) {

    Producto producto = productorepository.findById(id).orElse(null);
    return producto;
    
        
    }

  @Override
public void editProducto(Long id, Producto productoNuevo) {
    Producto productoExistente = this.findProducto(id);
    if (productoExistente != null) {
        productoExistente.setNombre(productoNuevo.getNombre());
        productoExistente.setMarca(productoNuevo.getMarca());
        productoExistente.setCosto(productoNuevo.getCosto());
        productoExistente.setCantidad_disponible(productoNuevo.getCantidad_disponible());
        this.SaveProducto(productoExistente);
    }
}





}

