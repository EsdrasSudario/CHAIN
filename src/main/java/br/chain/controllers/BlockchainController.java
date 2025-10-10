package br.chain.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.chain.models.Transaction;
import br.chain.services.BlockchainService;

@RestController
@RequestMapping("blockchain")
public class BlockchainController {
	
	@Autowired
	BlockchainService blockchainService;

    @PostMapping("/transaction")
    public ResponseEntity<String> addTransaction(@RequestBody Transaction transaction) {
    	return blockchainService.addTransaction(transaction);
    }

    @PostMapping("/register")
    public ResponseEntity<String> initBlockochain() {
    	return blockchainService.initBlockochain();
    }

}
