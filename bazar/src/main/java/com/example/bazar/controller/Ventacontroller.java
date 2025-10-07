package com.example.bazar.controller;

import com.example.bazar.dto.MayorVentaDTO;
import com.example.bazar.model.Producto;
import com.example.bazar.model.Venta;
import com.example.bazar.service.IVentaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Ventacontroller {

    @Autowired
    private IVentaService ventaService;

    @GetMapping("/ventas")
    public List<Venta> getVentas() {
        return ventaService.getVentas();
    }

    @GetMapping("/ventas/{id}")
    public Venta findVenta(@PathVariable Long id) {
        return ventaService.findVenta(id);
    }

    @PostMapping("/ventas/crear")
    public String saveVenta(@RequestBody Venta venta) {
        ventaService.saveVenta(venta);
        return "Venta creada correctamente ✅";
    }

    @DeleteMapping("/ventas/eliminar/{id}")
    public String deleteVenta(@PathVariable Long id) {
        ventaService.deleteVenta(id);
        return "Venta eliminada correctamente 🗑️";
    }

    @PutMapping("/ventas/editar/{id}")
    public String editVenta(@PathVariable Long id, @RequestBody Venta venta) {
        ventaService.editVenta(id, venta);
        return "Venta actualizada correctamente 🔄";
    }

    @GetMapping("/ventas/productos/{codigo_venta}")
    public List<Producto> productosDeVenta(@PathVariable Long codigo_venta) {
        // Llama al servicio que devuelve la venta por código
        Venta venta = ventaService.findVenta(codigo_venta);
        // Retorna directamente la lista de productos de esa venta
        return venta.getListaProductos();
    }

    @GetMapping("/ventas/fecha/{fecha}")
    public String ventasPorFecha(@PathVariable String fecha) {
        List<Venta> ventas = ventaService.getVentas();
        double totalMonto = 0;
        int cantidadVentas = 0;

        for (Venta v : ventas) {
            if (v.getFecha_venta().toString().equals(fecha)) {
                totalMonto += v.getTotal();
                cantidadVentas++;
            }
        }

        return "Fecha: " + fecha + ", Total ventas: " + cantidadVentas + ", Monto total: " + totalMonto;
    }

    @GetMapping("/ventas/mayorventa")
    public MayorVentaDTO mayorventa() {
        List<Venta> listaventas = ventaService.getVentas();
        
       Venta maxventa = null;
for (Venta v : listaventas) {
    if (maxventa == null || v.getTotal() > maxventa.getTotal()) {
        maxventa = v;
    }
}


        if (maxventa != null) {
            return new MayorVentaDTO(maxventa.getCodigo_venta(), maxventa.getTotal(), maxventa.getListaProductos().size(),maxventa.getUnCliente().getNombre(),maxventa.getUnCliente().getApellido() );

        } else
        {
             return null;
        }

    }
}