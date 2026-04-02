package edu.campus.request.application;

import edu.campus.request.domain.ServiceRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RequestQueryService {

    private final RequestFlowService flowService;

    public RequestQueryService(RequestFlowService flowService) {
        this.flowService = flowService;
    }

    public List<ServiceRequest> findTemplates() {
        return flowService.findAll();
    }
}
