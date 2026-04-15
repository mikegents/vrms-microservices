package com.champsoft.vrms.registration.infrastructure.acl;

import com.champsoft.vrms.registration.application.exception.CrossContextValidationException;
import com.champsoft.vrms.registration.application.port.out.AgentEligibilityPort;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class AgentEligibilityRestAdapter implements AgentEligibilityPort {

    private final RestTemplate restTemplate;

    public AgentEligibilityRestAdapter(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public boolean isEligible(String agentId) {
        try {
            String url = "http://localhost:8083/api/agents/" + agentId + "/eligibility";
            Boolean result = restTemplate.getForObject(url, Boolean.class);
            return Boolean.TRUE.equals(result);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new CrossContextValidationException("Agent not found: " + agentId);
        } catch (HttpClientErrorException ex) {
            throw new CrossContextValidationException("Could not validate agent: " + agentId);
        }
    }
}