package br.chain.models;

import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class Block {

	private int index;
    private List<Transaction> transactions;
    private String previousHash;
    private String hash;
    private long timestamp;

	public Block() {
		super();
	}

	public Block(int index, List<Transaction> transactions, String previousHash, String hash, long timestamp) {
		super();
		this.index = index;
		this.transactions = transactions;
		this.previousHash = previousHash;
		this.hash = hash;
		this.timestamp = timestamp;
	}

    public int getIndex() {
		return index;
	}
	public void setIndex(int index) {
		this.index = index;
	}
	public List<Transaction> getTransactions() {
		return transactions;
	}
	public void setTransactions(List<Transaction> transactions) {
		this.transactions = transactions;
	}
	public String getPreviousHash() {
		return previousHash;
	}
	public void setPreviousHash(String previousHash) {
		this.previousHash = previousHash;
	}
	public String getHash() {
		return hash;
	}
	public void setHash(String hash) {
		this.hash = hash;
	}
	public long getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}
	
}