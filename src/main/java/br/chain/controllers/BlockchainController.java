package br.chain.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import br.chain.models.Transaction;
import br.chain.services.BlockchainService;

@RestController
@RequestMapping("blockchain")
public class BlockchainController {
	
	@Autowired
	BlockchainService blockchainService;

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/init")
    public ResponseEntity<String> initBlockochain() {
    	return blockchainService.initBlockochain();
    }

	@PreAuthorize("hasRole('MODERATOR') or hasRole('ADMIN')")
	@PostMapping("/transaction")
    public ResponseEntity<String> addTransaction(@RequestBody Transaction transaction) {
    	return blockchainService.addTransaction(transaction);
    }

}
