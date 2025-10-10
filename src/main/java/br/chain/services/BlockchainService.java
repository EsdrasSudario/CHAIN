package br.chain.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import br.chain.models.Block;
import br.chain.models.Blockchain;
import br.chain.models.Transaction;
import br.chain.repository.BlockRepository;
import br.chain.repository.BlockchainRepository;
import br.chain.repository.TransactionRepository;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Component
@Service
public class BlockchainService {

	@Autowired
	Blockchain initBlockchain;
	
	@Autowired
	BlockRepository blockRepository;
	
	@Autowired
	BlockchainRepository blockchainRepository;
	
	@Autowired
	TransactionRepository transactionRepository;
	
    private Set<Transaction> pendingTransaction = new HashSet<>();
    private final int blockSizeLimit = 1;
        
    public ResponseEntity<String> addTransaction(Transaction transaction) {
        pendingTransaction.add(transaction);
        if (pendingTransaction.size() >= blockSizeLimit) {
            createBlock();
        }
        return ResponseEntity.ok("Transação criada.");
    }

    private void createBlock() {
    	//Converter Set para list > initBlockchain
    	/*
    	System.out.println("linha 51");
    	List<Block> lista = new ArrayList<>(initBlockchain.getChain());
    	System.out.println("linha 52");
    	Block previusBlock = lista.get(initBlockchain.getChain().size() - 1);
    	*/
    	List<Block> lista = new ArrayList<>(initBlockchain.getChain());
    	Block previusBlock = lista.get(initBlockchain.getChain().size() - 1);

    	System.out.println("linha 54");
    	Block newBlock = new Block();
    	System.out.println("linha 56");
        newBlock.setIndex(previusBlock.getIndex() + 1);
    	System.out.println("linha 58");
        newBlock.setPreviousHash(previusBlock.getHash());
    	System.out.println("linha 60");
        newBlock.setTransactions(pendingTransaction);
    	System.out.println("linha 62");
        newBlock.setTimestamp(System.currentTimeMillis());
    	System.out.println("linha 64");
        newBlock.setHash(calculateHash(newBlock));
    	System.out.println("linha 66");
        initBlockchain.getChain().add(newBlock);
    	System.out.println("linha 68");
        pendingTransaction.clear();
    	System.out.println("linha 70");
    }

    private String calculateHash(Block newBlock) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            String blockData = newBlock.getIndex() + newBlock.getTimestamp() + newBlock.getPreviousHash() + newBlock.getTransactions();
            byte[] hash = digest.digest(blockData.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    //@Bean
	public ResponseEntity<String> initBlockochain() {
		if(blockchainRepository.count() >= 1) {
			return ResponseEntity.ok("Não pode iniciar, pois já está iniciada !");
		}
 		Block genesisBlock = createGenesisBlock();
		Blockchain blockchain = new Blockchain();
		blockchain.setChain(new HashSet<>());
		blockchain.getChain().add(genesisBlock);
		blockchainRepository.save(blockchain);
		return ResponseEntity.ok("Iniciado Blockchain.");
   }
   
	private Block createGenesisBlock() {
		Block genesisBlock = new Block();
		genesisBlock.setIndex(0);
		genesisBlock.setTransactions(createGenesisTransaction());
		genesisBlock.setPreviousHash("0");
		genesisBlock.setHash("0");
		genesisBlock.setTimestamp(System.currentTimeMillis());
		blockRepository.save(genesisBlock);
		return genesisBlock;
	}

	private Set<Transaction> createGenesisTransaction() {
		Set<Transaction> genesisTransaction = new HashSet<>(); //ArrayList<>()
		Transaction transaction = new Transaction("0x12345678910abcdef", "0x10987654321zxcvb", 1.23);
		genesisTransaction.add(transaction);
		transactionRepository.save(transaction);
		return genesisTransaction;
	}
}