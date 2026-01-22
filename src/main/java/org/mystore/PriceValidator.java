package org.mystore;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class PriceValidator {
    @RestClient
    private ExternalService externalService;


    public PriceValidationResponse validate(Double price) {
        return externalService.validate(price);
    }
}
