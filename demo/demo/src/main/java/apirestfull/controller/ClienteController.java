package apirestfull.controller;

import apirestfull.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

import apirestfull.entity.ClienteEntity;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
	
	@Autowired
	private ClienteRepository clienteRepository;
	
	@GetMapping
	public List<ClienteEntity> listarClientes(){
		return clienteRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity listarCliente(@PathVariable Long id) {
		Optional<ClienteEntity> ClienteOpcional = clienteRepository.findById(id);
		if(ClienteOpcional.isPresent())
			return ResponseEntity.ok(ClienteOpcional.get());
			
		return ResponseEntity.notFound().build();
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ClienteEntity inserirCliente(@RequestBody ClienteEntity cliente) {
			
			return clienteRepository.save(cliente);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity atualizarCliente(@PathVariable Long id, @RequestBody ClienteEntity clienteNovo) {
		Optional<ClienteEntity> opc = clienteRepository.findById(id);
		
		if(opc.isPresent()) {
			clienteNovo.setId(opc.get().getId());
			return ResponseEntity.ok(clienteRepository.save(clienteNovo));
		}
		return ResponseEntity.notFound().build();
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity removerCliente(@PathVariable Long id) {
		Optional<ClienteEntity> opc = clienteRepository.findById(id);
		if(opc.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		clienteRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}
	
	@PostMapping("/plus") //Monitoria (Júlia)
	public List<ClienteEntity> inserirClientes(@RequestBody List<ClienteEntity> clientes){
		for(int i = 0; i < clientes.size(); i++)
			clienteRepository.save(clientes.get(i));
		return clientes;
	}
	
	@PutMapping("/alterplus")  //Monitoria (Júlia)
	public String alterarClientes(@RequestBody List<ClienteEntity> clientes) {
		Optional<ClienteEntity> opc = null;
		Long notfound[] = null;
		int size = 0;
		int i = 0;
		while( i < clientes.size()) {
			opc = clienteRepository.findById(clientes.get(i).getId());
			if(opc.isPresent())
				clienteRepository.save(clientes.get(i));
			else {
				notfound[size] = clientes.get(i).getId();
				size++;
			}
			i++;
		}
		return "Atualizações feitas com sucesso! ";
	}
}
