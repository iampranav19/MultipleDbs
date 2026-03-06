package com.pranav.services;
import com.pranav.entity.offers.Offer;
import com.pranav.entity.products.Product;
import com.pranav.entity.repository.offer.OfferRepository;
import com.pranav.entity.repository.product.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductOfferService {

    private final ProductRepository productRepository;
    private final OfferRepository offerRepository;

    public ProductOfferService(ProductRepository productRepository,
                               OfferRepository offerRepository) {
        this.productRepository = productRepository;
        this.offerRepository = offerRepository;
    }

    @Transactional
    public void saveProductAndOffer(Product product, Offer offer) {

        productRepository.save(product);   // DB1
        offerRepository.save(offer);       // DB2
    }
}