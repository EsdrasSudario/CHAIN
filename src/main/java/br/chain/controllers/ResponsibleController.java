package br.chain.controllers;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.chain.Dtos.ResponsibleDto;
import br.chain.models.Responsible;
import br.chain.repository.ResponsibleRepository;
import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class ResponsibleController {
	
	@Autowired
	ResponsibleRepository responsibleRepository;
	
	@PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
	@PostMapping("/responsaveis")
	public ResponseEntity<Responsible> saveResponsible(@RequestBody @Valid ResponsibleDto responsibleDto){
		var responsible = new Responsible();
		BeanUtils.copyProperties(responsibleDto, responsible);
		return ResponseEntity.status(HttpStatus.CREATED).body(responsibleRepository.save(responsible));
	}
	
	@PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
	@GetMapping("/responsaveis")
	public ResponseEntity<List<Responsible>> getAllResponsibles(){
		List<Responsible> responsiblesList = responsibleRepository.findAll();
		if(!responsiblesList.isEmpty()) {
			for(Responsible responsible : responsiblesList) {
				UUID id = responsible.getId();
				responsible.add(linkTo(methodOn(ResponsibleController.class).getOneResponsible(id)).withSelfRel());
			}
		}
		return ResponseEntity.status(HttpStatus.OK).body(responsiblesList);
	}

	@PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
	@GetMapping("/responsaveis/{id}")
	public ResponseEntity<Object> getOneResponsible(@PathVariable(value="id") UUID id){
		Optional<Responsible> responsible0 = responsibleRepository.findById(id);
		if(responsible0.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Responsável não encontrado.");
		}
		responsible0.get().add(linkTo(methodOn(ResponsibleController.class).getAllResponsibles()).withSelfRel());
		return ResponseEntity.status(HttpStatus.OK).body(responsible0.get());
	}
	
	@PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
	@PutMapping("/responsaveis/{id}")
	public ResponseEntity<Object> updateResponsible(@PathVariable(value="id") UUID id, @RequestBody @Valid ResponsibleDto ResponsibleDto){
		Optional<Responsible> responsible0 = responsibleRepository.findById(id);
		if(responsible0.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Responsável não encontrado.");
		}
		var responsible = responsible0.get();
		BeanUtils.copyProperties(ResponsibleDto, responsible);
		return ResponseEntity.status(HttpStatus.OK).body(responsibleRepository.save(responsible));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/responsaveis/{id}")
	public ResponseEntity<Object> deleteResponsible(@PathVariable(value="id") UUID id){
		Optional<Responsible> responsible0 = responsibleRepository.findById(id);
		if(responsible0.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Responsável não encontrado.");
		}
		responsibleRepository.delete(responsible0.get());
		return ResponseEntity.status(HttpStatus.OK).body("Responsável deletado com sucesso.");
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/responsáveis")
	public ResponseEntity<Object> deleteAllResponsibles(){
		responsibleRepository.deleteAll();
		List<Responsible> responsiblesList = responsibleRepository.findAll();
		if(responsiblesList.isEmpty()) {
			return ResponseEntity.status(HttpStatus.OK).body("Responsáveis deletados com sucesso.");
		}
		return ResponseEntity.status(HttpStatus.FOUND).body("Ainda constam Responsáveis.");
	}
}
