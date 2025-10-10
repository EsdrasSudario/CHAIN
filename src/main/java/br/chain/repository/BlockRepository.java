package br.chain.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.chain.models.Block;

@Repository
public interface BlockRepository extends JpaRepository<Block, UUID> {

}
