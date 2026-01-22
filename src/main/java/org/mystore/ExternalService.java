package org.mystore;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;


@RegisterRestClient(baseUri = "http://localhost:9090")
@ApplicationScoped
public interface ExternalService {

    @GET
    @Path("/price/checker")
    PriceValidationResponse validate(@QueryParam("price") Double price);

}
