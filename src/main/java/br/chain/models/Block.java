package br.chain.models;

import java.io.Serializable;
import java.util.Set;
import java.util.UUID;

import org.springframework.hateoas.RepresentationModel;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

//@Component
@Entity
@Table(name = "blocks")
public class Block extends RepresentationModel<Responsible> implements Serializable{
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private UUID id;
	private int index;
	@OneToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "block_transactions", joinColumns = @JoinColumn(name = "block_id"), inverseJoinColumns = @JoinColumn(name = "transactions_id"))
	private Set<Transaction> transactions;
    private String previousHash;
    private String hash;
    private long timestamp;

	public Block() {
		super();
	}

	public Block(int index, Set<Transaction> transactions, String previousHash, String hash, long timestamp) {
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
	public Set<Transaction> getTransactions() {
		return transactions;
	}
	public void setTransactions(Set<Transaction> transactions) {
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