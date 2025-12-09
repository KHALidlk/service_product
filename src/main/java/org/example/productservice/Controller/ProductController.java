package org.example.productservice.Controller;

import org.example.productservice.Service.ServiceProduct;
import org.example.productservice.dto.DtoProduct;
import org.example.productservice.entity.Product;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProductController {
    private final ServiceProduct serviceProduct;
    public ProductController(ServiceProduct serviceProduct) {
        this.serviceProduct = serviceProduct;
    }

    @GetMapping("/products")
    public Iterable<DtoProduct> getAllProducts(){
       return  serviceProduct.getAllProducts();
    }
    @GetMapping("/products/{id}")
    public DtoProduct getProductById(Long id){
        return serviceProduct.getProductById(id).orElseThrow();
    }
    @PostMapping("/product")
    public void saveProduct(@RequestBody DtoProduct product){
        Product pro = new Product();
        pro.setName(product.getName());
        pro.setDescription(product.getDescription());
        pro.setPrice(product.getPrice());
            serviceProduct.saveProduct(pro);
    }
    @GetMapping("/order")
    public String getAllOrder(){
        return serviceProduct.getAllOrder();
    }

}
