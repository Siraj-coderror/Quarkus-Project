package org.mystore;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.net.URI;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Path("/product")
public class ProductResource {
    @Inject
    private ProductRepository productRepository;
    @Inject
    private PriceValidator priceValidator;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllProduct() {
        List<Product> products = productRepository.listAll();
        return Response.ok(products).build();
    }

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Transactional
    public Response addProduct(Product product) {
        PriceValidationResponse validatorResp = priceValidator.validate(product.getPrice());
        if (validatorResp.valid()) {
            productRepository.persist(product);
            if (productRepository.isPersistent(product)) {
                return Response.created(URI.create("/product/" + product.getId())).build();
            }
        }
        return Response.status(Response.Status.BAD_REQUEST).build();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getProduct(@PathParam("id") Long id) {
        Optional<Product> product = productRepository.findByIdOptional(id);
        if (product.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(product).build();
    }

    @PATCH
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @Transactional
    public Response updateProduct(@PathParam("id") Long id, Product product) {
        PriceValidationResponse validatorResp = priceValidator.validate(product.getPrice());
        if(!validatorResp.valid()) return Response.status(Response.Status.BAD_REQUEST).build();
        Optional<Product> productOptional = productRepository.findByIdOptional(id);
        if (productOptional.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        Product productFromDB = productOptional.get();
        productFromDB.setProductName(product.getProductName());
        productFromDB.setDescription(product.getDescription());
        productFromDB.setPrice(product.getPrice());
        productRepository.persist(productFromDB);
        if (productRepository.isPersistent(productFromDB)) {
            return Response.ok(URI.create("/product/" + productFromDB.getId())).build();
        }
        return Response.status(Response.Status.BAD_REQUEST).build();
    }

    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    public Response deleteProduct(@PathParam("id") Long id) {
        boolean isDeleted = productRepository.deleteById(id);
        if (isDeleted) {
            return Response.noContent().build();
        }
        return Response.status(Response.Status.BAD_REQUEST).build();
    }


}
