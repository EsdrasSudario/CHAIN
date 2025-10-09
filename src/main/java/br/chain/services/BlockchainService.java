package br.chain.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import br.chain.models.Block;
import br.chain.models.Blockchain;
import br.chain.models.Transaction;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

@Service
public class BlockchainService {

	@Autowired
	Blockchain blockchain;
    private List<Transaction> pendingTransaction = new ArrayList<>();
    private final int blockSizeLimit = 1;

    public ResponseEntity<String> addTransaction(Transaction transaction) {
        pendingTransaction.add(transaction);
        if (pendingTransaction.size() >= blockSizeLimit) {
            createBlock();
        }
        return ResponseEntity.ok("Bloco criado.");
    }

    private void createBlock() {
    	Block previusBlock = blockchain.getChain().get(blockchain.getChain().size() - 1);
        Block newBlock = new Block();
        newBlock.setIndex(previusBlock.getIndex() + 1);
        newBlock.setPreviousHash(previusBlock.getHash());
        newBlock.setTransactions(pendingTransaction);
        newBlock.setTimestamp(System.currentTimeMillis());
        newBlock.setHash(calculateHash(newBlock));
        blockchain.getChain().add(newBlock);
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
}