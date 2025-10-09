package br.chain;

import java.util.ArrayList;
import java.util.List;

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
	public Blockchain blockochain() {
		Block genesisBlock = createGenesisBlock();
		Blockchain intBlockchain = new Blockchain();
		intBlockchain.setChain(new ArrayList<>());
		intBlockchain.getChain().add(genesisBlock);
		return intBlockchain;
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

	private static List<Transaction> createGenesisTransaction() {
		List<Transaction> genesisTransaction = new ArrayList<>();
		genesisTransaction.add( new Transaction("0x12345678910abcdef", "0x10987654321zxcvb", 1.23));
		System.out.println("Feito");
		return genesisTransaction;
	}

}
