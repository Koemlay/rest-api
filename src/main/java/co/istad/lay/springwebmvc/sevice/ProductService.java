package co.istad.lay.springwebmvc.sevice;

import co.istad.lay.springwebmvc.dto.CreateProductRequest;
import co.istad.lay.springwebmvc.dto.ProductResponse;
import org.springframework.data.domain.Page;


public interface ProductService {

    // Define your logic here...

    Page<ProductResponse> getAll(int pageNumber, int pageSize);

    ProductResponse createNew(CreateProductRequest createProductRequest);
}









