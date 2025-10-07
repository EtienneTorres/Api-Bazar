
package com.example.bazar.controller;

import com.example.bazar.model.Cliente;
import com.example.bazar.service.IClienteService;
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
public class ClienteController {
    
      @Autowired
    private IClienteService clienteService;

    // 👉 Traer todos los clientes
    @GetMapping("/clientes")
    public List<Cliente> getClientes() {
        return clienteService.getClientes();
    }

    // 👉 Traer un cliente por ID
    @GetMapping("/clientes/{id}")
    public Cliente findCliente(@PathVariable Long id) {
        return clienteService.findCliente(id);
    }

    // 👉 Crear un cliente
    @PostMapping("/clientes/crear")
    public String saveCliente(@RequestBody Cliente cliente) {
        clienteService.SaveCliente(cliente);
        return "Cliente creado exitosamente ✅";
    }

    // 👉 Eliminar un cliente por ID
    @DeleteMapping("clientes/eliminar/{id}")
    public String deleteCliente(@PathVariable Long id) {
        clienteService.deleteCliente(id);
        return "Cliente eliminado correctamente 🗑️";
    }

    // 👉 Editar un cliente por ID (PUT)
    @PutMapping("/clientes/editar/{id}")
    public Cliente editCliente(@PathVariable Long id, @RequestBody Cliente cliente) {
       
        clienteService.editCliente(id, cliente);
        
        return clienteService.findCliente(id);
    }
}
