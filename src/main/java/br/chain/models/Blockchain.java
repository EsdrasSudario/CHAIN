package br.chain.models;

import java.util.Set;
import java.util.UUID;
import org.springframework.stereotype.Component;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Component
@Entity
@Table(name = "Blockchain")
public class Blockchain{

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private UUID id;

	@OneToMany(mappedBy = "index")
	private Set<Block> chain;
	
	public Blockchain() {
		super();
	}
	
	public Blockchain(Set<Block> chain) {
		this.chain = chain;
	}

	public Set<Block> getChain() {
		return chain;
	}

	public void setChain(Set<Block> chain) {
		this.chain = chain;
	}

}