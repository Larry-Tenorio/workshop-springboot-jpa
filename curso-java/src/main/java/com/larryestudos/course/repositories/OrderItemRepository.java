package com.larryestudos.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.larryestudos.course.entities.OrderItem;
import com.larryestudos.course.entities.pk.OrderItemPK;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK> {

}
