package com.champsoft.vrms.registration.infrastructure.acl;

import com.champsoft.vrms.registration.application.exception.CrossContextValidationException;
import com.champsoft.vrms.registration.application.port.out.AgentEligibilityPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class AgentEligibilityRestAdapter implements AgentEligibilityPort {

    private final RestTemplate restTemplate;
    private final String agentsServiceUrl;

    public AgentEligibilityRestAdapter(
            RestTemplate restTemplate,
            @Value("${vrms.services.agents-url}") String agentsServiceUrl
    ) {
        this.restTemplate = restTemplate;
        this.agentsServiceUrl = agentsServiceUrl;
    }

    @Override
    public boolean isEligible(String agentId) {
        try {
            String url = agentsServiceUrl + "/api/agents/" + agentId + "/eligibility";
            Boolean result = restTemplate.getForObject(url, Boolean.class);
            return Boolean.TRUE.equals(result);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new CrossContextValidationException("Agent not found: " + agentId);
        } catch (HttpClientErrorException ex) {
            throw new CrossContextValidationException("Could not validate agent: " + agentId);
        }
    }
}
