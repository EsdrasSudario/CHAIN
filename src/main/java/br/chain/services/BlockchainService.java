package br.chain.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import br.chain.models.Block;
import br.chain.models.Blockchain;
import br.chain.models.Transaction;
import br.chain.repository.BlockchainRepository;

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
	BlockchainRepository blockchainRepository;
	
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
    	List<Block> lista = new ArrayList<>(initBlockchain.getChain());
    	Block previusBlock = lista.get(initBlockchain.getChain().size() - 1);
        Block newBlock = new Block();
        newBlock.setIndex(previusBlock.getIndex() + 1);
        newBlock.setPreviousHash(previusBlock.getHash());
        newBlock.setTransactions(pendingTransaction);
        newBlock.setTimestamp(System.currentTimeMillis());
        newBlock.setHash(calculateHash(newBlock));
        initBlockchain.getChain().add(newBlock);
        pendingTransaction.clear();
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
 		Block genesisBlock = createGenesisBlock();
		Blockchain blockchain = new Blockchain();
		blockchain.setChain(new HashSet<>());
		blockchain.getChain().add(genesisBlock);
		blockchainRepository.save(blockchain);
		return ResponseEntity.ok(blockchain.toString());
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