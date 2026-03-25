package co.istad.lay.springwebmvc.repository;

import co.istad.lay.springwebmvc.domain.OrderLine;
import org.springframework.data.repository.CrudRepository;

public interface OrderLineRepository extends
        CrudRepository<OrderLine, Integer> {
}
