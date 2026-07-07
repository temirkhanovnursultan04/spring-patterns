package kz.nurs.springpatterns.client;

import kz.nurs.springpatterns.entity.Employee;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class HRClientRest implements HRClient {

    private final RestTemplate restTemplate;

    public HRClientRest(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public boolean isEmployeeExist(Long id) {
        Employee emp = null;
        try {
            emp = restTemplate.getForObject("http://localhost:8080:api/service/employees/" + id, Employee.class);
        } catch (Exception e) {
            throw new RuntimeException("No connection" + e);
        }
        return emp != null;
    }
}
