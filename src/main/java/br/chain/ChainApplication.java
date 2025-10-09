package br.chain;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import br.chain.models.Block;
import br.chain.models.Blockchain;
import br.chain.models.Transaction;

@SpringBootApplication
public class ChainApplication {

	public static void main(String[] args) {
		SpringApplication.run(ChainApplication.class, args);
	}
	
	@Bean
	public Blockchain initBlockochain() {
		Block genesisBlock = createGenesisBlock();
		Blockchain blockchain = new Blockchain();
		blockchain.setChain(new ArrayList<>());
		blockchain.getChain().add(genesisBlock);
		return blockchain;
	}

	private static Block createGenesisBlock() {
		Block genesisBlock = new Block();
		genesisBlock.setIndex(0);
		genesisBlock.setTransactions(createGenesisTransaction());
		genesisBlock.setPreviousHash("0");
		genesisBlock.setHash("0");
		genesisBlock.setTimestamp(System.currentTimeMillis());
		return genesisBlock;
	}

	private static Set<Transaction> createGenesisTransaction() {
		Set<Transaction> genesisTransaction = new HashSet<>(); //ArrayList<>()
		genesisTransaction.add( new Transaction("0x12345678910abcdef", "0x10987654321zxcvb", 1.23));
		return genesisTransaction;
	}
}