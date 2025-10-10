package br.chain.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.chain.models.Trace;

@Repository
public interface TraceRepository extends JpaRepository<Trace, UUID> {

}
