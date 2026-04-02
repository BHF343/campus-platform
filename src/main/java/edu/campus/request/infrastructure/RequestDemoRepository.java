package edu.campus.request.infrastructure;

import edu.campus.request.domain.ServiceRequest;
import edu.campus.shared.demo.DemoDataFactory;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class RequestDemoRepository {

    private final List<ServiceRequest> requests = new ArrayList<>(DemoDataFactory.requestTemplatesForStudentsToImplement());

    public List<ServiceRequest> findAll() {
        return requests;
    }

    public Optional<ServiceRequest> findById(String id) {
        return requests.stream().filter(item -> item.getId().equals(id)).findFirst();
    }
}
