package edu.campus.request.infrastructure;

import edu.campus.request.domain.ServiceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RequestJpaRepository extends JpaRepository<ServiceRequest, String> {
}
