package co.istad.lay.springwebmvc.dto;

import java.math.BigDecimal;

public record UpdateProductRequest(

        String name,

        BigDecimal price,

        Boolean status
) {
}
