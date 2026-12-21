package ma.enset.ebank.creditservice.repository;

import ma.enset.ebank.creditservice.entities.CreditRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CreditRequestRepository extends JpaRepository<CreditRequest, String> {
    List<CreditRequest> findByClientIdOrderByCreatedAtDesc(String clientId);
}