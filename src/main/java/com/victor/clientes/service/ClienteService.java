package com.victor.clientes.service;

import com.victor.clientes.dto.ClienteRequest;
import com.victor.clientes.dto.ClienteResponse;
import com.victor.clientes.entity.Cliente;
import com.victor.clientes.exception.BusinessException;
import com.victor.clientes.exception.ResourceNotFoundException;
import com.victor.clientes.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public ClienteResponse cadastrar(ClienteRequest request) {
        validarDuplicidadeCadastro(request);

        Cliente cliente = new Cliente();
        cliente.setNome(request.getNome());
        cliente.setCpf(request.getCpf());
        cliente.setEmail(request.getEmail());
        cliente.setTelefone(request.getTelefone());

        return toResponse(clienteRepository.save(cliente));
    }

    public ClienteResponse alterar(Long id, ClienteRequest request) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado para o id " + id));

        validarDuplicidadeAlteracao(id, request);

        cliente.setNome(request.getNome());
        cliente.setCpf(request.getCpf());
        cliente.setEmail(request.getEmail());
        cliente.setTelefone(request.getTelefone());

        return toResponse(clienteRepository.save(cliente));
    }

    public ClienteResponse buscarPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado para o id " + id));
        return toResponse(cliente);
    }

    public List<ClienteResponse> pesquisar(String nome, String cpf) {
        if (cpf != null && !cpf.isBlank()) {
            Cliente cliente = clienteRepository.findByCpf(cpf)
                    .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado para o CPF informado"));
            return List.of(toResponse(cliente));
        }

        if (nome != null && !nome.isBlank()) {
            return clienteRepository.findByNomeContainingIgnoreCase(nome)
                    .stream()
                    .map(this::toResponse)
                    .toList();
        }

        return clienteRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private void validarDuplicidadeCadastro(ClienteRequest request) {
        if (clienteRepository.existsByCpf(request.getCpf())) {
            throw new BusinessException("Já existe cliente cadastrado com este CPF");
        }
        if (clienteRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Já existe cliente cadastrado com este email");
        }
    }

    private void validarDuplicidadeAlteracao(Long id, ClienteRequest request) {
        if (clienteRepository.existsByCpfAndIdNot(request.getCpf(), id)) {
            throw new BusinessException("Outro cliente já utiliza este CPF");
        }
        if (clienteRepository.existsByEmailAndIdNot(request.getEmail(), id)) {
            throw new BusinessException("Outro cliente já utiliza este email");
        }
    }

    private ClienteResponse toResponse(Cliente cliente) {
        return new ClienteResponse(
                cliente.getId(),
                cliente.getNome(),
                cliente.getCpf(),
                cliente.getEmail(),
                cliente.getTelefone()
        );
    }
}
