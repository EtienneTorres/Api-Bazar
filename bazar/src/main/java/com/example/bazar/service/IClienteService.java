package com.example.bazar.service;

import com.example.bazar.model.Cliente;
import com.example.bazar.model.Producto;
import java.util.List;

public interface IClienteService {
    
    
     public List<Cliente>getClientes();

    public void SaveCliente( Cliente cliente);

    public void deleteCliente(Long id);

    public Cliente findCliente(Long id);

    public void editCliente(Long id,Cliente cliente);
}
