package edu.campus.request.application;

import edu.campus.request.domain.ServiceRequest;
import edu.campus.request.infrastructure.RequestDemoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RequestFlowService {

    private final RequestDemoRepository repository;

    public RequestFlowService(RequestDemoRepository repository) {
        this.repository = repository;
    }

    public List<ServiceRequest> findAll() {
        return repository.findAll();
    }

    public void submit(String requestId) {
        findRequired(requestId).submit("student-demo");
    }

    public void startProcessing(String requestId) {
        findRequired(requestId).startProcessing("staff-demo");
    }

    public void returnForMoreInfo(String requestId) {
        findRequired(requestId).returnForMoreInfo("staff-demo", "材料不完整，请补充证明材料");
    }

    public void resubmit(String requestId) {
        findRequired(requestId).resubmit("student-demo");
    }

    public void approve(String requestId) {
        findRequired(requestId).approve("staff-demo", "审核通过，可进入下一环节");
    }

    private ServiceRequest findRequired(String requestId) {
        return repository.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("request not found: " + requestId));
    }
}
