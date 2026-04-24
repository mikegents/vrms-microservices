package com.champsoft.vrms.registration.infrastructure.acl;

import com.champsoft.vrms.registration.application.exception.CrossContextValidationException;
import com.champsoft.vrms.registration.application.port.out.VehicleEligibilityPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class VehicleEligibilityRestAdapter implements VehicleEligibilityPort {

    private final RestTemplate restTemplate;
    private final String carsServiceUrl;

    public VehicleEligibilityRestAdapter(
            RestTemplate restTemplate,
            @Value("${vrms.services.cars-url}") String carsServiceUrl
    ) {
        this.restTemplate = restTemplate;
        this.carsServiceUrl = carsServiceUrl;
    }

    @Override
    public boolean isEligible(String vehicleId) {
        try {
            String url = carsServiceUrl + "/api/cars/" + vehicleId + "/eligibility";
            Boolean result = restTemplate.getForObject(url, Boolean.class);
            return Boolean.TRUE.equals(result);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new CrossContextValidationException("Vehicle not found: " + vehicleId);
        } catch (HttpClientErrorException ex) {
            throw new CrossContextValidationException("Could not validate vehicle: " + vehicleId);
        }
    }
}
