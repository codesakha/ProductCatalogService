package com.example.productcatlogservice.services;
import com.example.productcatlogservice.dtos.FakeStoreProductDto;
import com.example.productcatlogservice.dtos.ProductDto;
import com.example.productcatlogservice.models.Product;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class ProductService implements IProductService {
    private CommonApiService commonApiService;

    public ProductService(CommonApiService commonApiService) {
        this.commonApiService = commonApiService;
    }

    public Product getProductDetailsById(Long id) {
        ResponseEntity<FakeStoreProductDto> fakeStoreProductDto = commonApiService.callApiWithResponse(
                "https://fakestoreapi.com/products/"+id,
                HttpMethod.GET,
                null,
                null,
                FakeStoreProductDto.class
        ).block();

        if (fakeStoreProductDto.hasBody() && fakeStoreProductDto.getStatusCode().value() == 200)
            return fromFakeProductToProduct(fakeStoreProductDto.getBody());

        return null;
    }

    public Product replaceProduct(Long id, Product product){
        ResponseEntity<FakeStoreProductDto> fakeStoreProductDto = commonApiService.callApiWithResponse(
                "https://fakestoreapi.com/products/"+id,
                HttpMethod.PUT,
                product,
                null,
                FakeStoreProductDto.class
        ).block();

        if (fakeStoreProductDto.hasBody() && fakeStoreProductDto.getStatusCode().value() == 200)
            return fromFakeProductToProduct(fakeStoreProductDto.getBody());

        return null;
    }

    @Override
    public Product createProduct(Product product){
        return null;
    }


    private Product fromFakeProductToProduct(FakeStoreProductDto dto){
        Product product = new Product();
        product.setId(dto.getId());
        product.setName(dto.getTitle());
        product.setImageUrl(dto.getImage());
        return product;
    }

    @Override
    public Product getProductBasedOnUserRole(Long productId, Long userId) {
        return null;
    }
}
