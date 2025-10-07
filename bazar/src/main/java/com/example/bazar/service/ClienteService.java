package com.example.bazar.service;

import com.example.bazar.model.Cliente;
import com.example.bazar.model.Producto;
import com.example.bazar.repository.ClienteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

 @Service
public class ClienteService implements IClienteService {

    @Autowired
    ClienteRepository Clienterepository;

    @Override
    public List<Cliente> getClientes() {

        List<Cliente> listaclientes = Clienterepository.findAll();
        return listaclientes;
    }

    @Override
    public void SaveCliente(Cliente cliente) {

        Clienterepository.save(cliente);

    }

    @Override
    public void deleteCliente(Long id) {

        Clienterepository.deleteById(id);
    }

    @Override
    public Cliente findCliente(Long id) {

        Cliente cliente = Clienterepository.findById(id).orElse(null);
        return cliente;
    }

    @Override
    public void editCliente(Long id, Cliente cliente) {

        Cliente clienteexistente = this.findCliente(id);

        if (clienteexistente != null) {
            clienteexistente.setNombre(cliente.getNombre());
            clienteexistente.setApellido(cliente.getApellido());
            clienteexistente.setDni(cliente.getDni());
            this.SaveCliente(cliente);
        }

    }
}
