package com.example.bazar.service;

import com.example.bazar.model.Venta;
import com.example.bazar.repository.VentaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


 @Service
public class VentaService implements IVentaService{
    
    
    
    @Autowired
    private VentaRepository ventarepo;

    @Override
    public List<Venta> getVentas() {
        
        List <Venta> listaVentas = ventarepo.findAll();
        return listaVentas;
    }

    @Override
    public void saveVenta(Venta venta) {
        
       ventarepo.save(venta);
    }

    @Override
    public void deleteVenta(Long id) {
        
        ventarepo.deleteById(id);
    }

    @Override
    public Venta findVenta(Long id) {
        Venta venta = ventarepo.findById(id).orElse(null);
        return venta;
    }

    @Override
    public void editVenta(Long id,Venta ventaNueva) {
        
        
         Venta ventaExistente = this.findVenta(id);

        if (ventaExistente != null) {
            ventaExistente.setFecha_venta(ventaNueva.getFecha_venta());
            ventaExistente.setTotal(ventaNueva.getTotal());
            ventaExistente.setListaProductos(ventaNueva.getListaProductos());
            ventaExistente.setUnCliente(ventaNueva.getUnCliente());

            this.saveVenta(ventaExistente);
        }
    }
        
    
   
   
}
