package co.istad.lay.springwebmvc.controller;

import co.istad.lay.springwebmvc.dto.CreateProductRequest;
import co.istad.lay.springwebmvc.dto.ProductDto;
import co.istad.lay.springwebmvc.dto.ProductResponse;
import co.istad.lay.springwebmvc.dto.UpdateProductRequest;
import co.istad.lay.springwebmvc.sevice.ProductService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@Slf4j
public class ProductController {

    private final ProductService productService;
    public ProductController( ProductService productService) {
        this.productService = productService;
    }
    @PatchMapping("/{code}")
    public ProductResponse patchByCode(
            @PathVariable String code,
            @RequestBody
            ProductDto productDto
    ) {
        log.info("patchByCode: {}, newData: {}",
                code,
                productDto);
        return null;
    }

    @PutMapping("/{code}")
    public ProductResponse updateByCode(
            @PathVariable String code,
            @RequestBody
            UpdateProductRequest updateProductRequest
    ) {
        log.info("updateByCode: {}, newData: {}",
                code,
                updateProductRequest);
        return null;
    }

    @DeleteMapping("/{code}")
    public ProductResponse deleteByCode(@PathVariable String code) {
        log.info("deleteByCode: {}", code);
        return null;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ProductResponse createNew(
            @Valid @RequestBody
            CreateProductRequest createProductRequest
    ) {
        log.info("createNew: {}", createProductRequest);
        return productService.createNew(createProductRequest);
    }

    @GetMapping("/{code}")
    public ProductResponse getByCode(@PathVariable String code) {
        log.info("getByCode: {}", code);
        return null;
    }

    @GetMapping
    public List<ProductResponse> getAll(
            @RequestParam(required = false, defaultValue = "0") int pageNum,
            @RequestParam(required = false, defaultValue = "20") int pageSize
    ) {
        log.info("getAll with pageNumber: {} and pageSize: {}", pageNum, pageSize);
        return List.of();
    }

}

