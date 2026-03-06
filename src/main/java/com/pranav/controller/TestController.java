package com.pranav.controller;

import com.pranav.entity.offers.Offer;
import com.pranav.entity.products.Product;
import com.pranav.services.ProductOfferService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    private final ProductOfferService service;

    public TestController(ProductOfferService service) {
        this.service = service;
    }

    @PostMapping("/save")
    public String save() {

        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(50000.0);
        product.setQuantity(5);

        Offer offer = new Offer();
        offer.setTitle("Summer Sale");
        offer.setDiscount(10.0);
        offer.setDescription("10% Off");

        service.saveProductAndOffer(product, offer);
        return "Saved";
    }
}