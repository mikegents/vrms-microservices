package com.champsoft.vrms.registration.infrastructure.acl;

import com.champsoft.vrms.registration.application.exception.CrossContextValidationException;
import com.champsoft.vrms.registration.application.port.out.OwnerEligibilityPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class OwnerEligibilityRestAdapter implements OwnerEligibilityPort {

    private final RestTemplate restTemplate;
    private final String ownersServiceUrl;

    public OwnerEligibilityRestAdapter(
            RestTemplate restTemplate,
            @Value("${vrms.services.owners-url}") String ownersServiceUrl
    ) {
        this.restTemplate = restTemplate;
        this.ownersServiceUrl = ownersServiceUrl;
    }

    @Override
    public boolean isEligible(String ownerId) {
        try {
            String url = ownersServiceUrl + "/api/owners/" + ownerId + "/eligibility";
            Boolean result = restTemplate.getForObject(url, Boolean.class);
            return Boolean.TRUE.equals(result);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new CrossContextValidationException("Owner not found: " + ownerId);
        } catch (HttpClientErrorException ex) {
            throw new CrossContextValidationException("Could not validate owner: " + ownerId);
        }
    }
}
