package co.istad.lay.springwebmvc.repository;

import co.istad.lay.springwebmvc.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderRepository extends
        JpaRepository<Order, UUID> {
}
