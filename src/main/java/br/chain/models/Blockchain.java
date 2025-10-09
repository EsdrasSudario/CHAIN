package br.chain.models;

import java.util.List;

public class Blockchain {

	private List<Block> chain;
	
	public Blockchain() {
		super();
	}
	
	public Blockchain(List<Block> chain) {
		this.chain = chain;
	}

	public List<Block> getChain() {
		return chain;
	}

	public void setChain(List<Block> chain) {
		this.chain = chain;
	}

}