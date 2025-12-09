package org.example.productservice.Service;

import org.example.productservice.Repository.RepoProduct;
import org.example.productservice.dto.DtoProduct;
import org.example.productservice.entity.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class ServiceProduct {
    private  final RepoProduct repoProduct;
    private final RestTemplate restTemplate;
    public ServiceProduct(RepoProduct repoProduct, RestTemplate restTemplate) {
        this.restTemplate = restTemplate;this.repoProduct = repoProduct;
    }
    public Optional<DtoProduct> getProductById(Long id){
        return repoProduct.findById(id).map(pro -> new DtoProduct());
    }
    public Iterable<DtoProduct> getAllProducts(){
        return StreamSupport.stream(repoProduct.findAll().spliterator(),false).map(pro -> new DtoProduct(pro.getId(),pro.getName(),pro.getDescription(),pro.getPrice())).collect(Collectors.toList());
    }
    public void saveProduct(Product product)
    {
        repoProduct.save(product);
    }
    public String getAllOrder(){
        return restTemplate.getForObject("http://ORDERSERVICE/api/orders",String.class);
    }
}

