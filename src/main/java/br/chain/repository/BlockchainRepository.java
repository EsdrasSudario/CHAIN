package br.chain.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.chain.models.Blockchain;

@Repository
public interface BlockchainRepository extends JpaRepository<Blockchain, UUID>{
	boolean existsById(UUID id);

}
