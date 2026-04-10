package edu.campus.request.application;

import edu.campus.request.domain.ServiceRequest;
import edu.campus.request.infrastructure.RequestJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RequestService {

    @Autowired
    private RequestJpaRepository requestRepository;

    @Transactional(readOnly = true)
    public List<ServiceRequest> findAll() {
        return requestRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<ServiceRequest> findById(String id) {
        return requestRepository.findById(id);
    }

    public ServiceRequest save(ServiceRequest request) {
        return requestRepository.save(request);
    }

    public void deleteById(String id) {
        requestRepository.deleteById(id);
    }

    public boolean existsById(String id) {
        return requestRepository.existsById(id);
    }
}
